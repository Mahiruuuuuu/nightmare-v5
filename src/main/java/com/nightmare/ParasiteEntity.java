package com.nightmare;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

/** A small parasite that climbs onto a mob's head and takes it over. It never infects players. */
public class ParasiteEntity extends Monster {
	private static final float TAKEOVER_TICKS = 140.0F;
	private static final int MAX_NEARBY = 30;
	private static final EntityDataAccessor<Float> PROGRESS =
			SynchedEntityData.defineId(ParasiteEntity.class, EntityDataSerializers.FLOAT);
	private static final EntityDataAccessor<Float> HOST_WIDTH =
			SynchedEntityData.defineId(ParasiteEntity.class, EntityDataSerializers.FLOAT);
	private static final EntityDataAccessor<Float> HOST_HEIGHT =
			SynchedEntityData.defineId(ParasiteEntity.class, EntityDataSerializers.FLOAT);

	private Mob host;
	private LivingEntity prey;

	public ParasiteEntity(EntityType<? extends ParasiteEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder attributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 10.0)
				.add(Attributes.ATTACK_DAMAGE, 3.0)
				.add(Attributes.MOVEMENT_SPEED, 0.38)
				.add(Attributes.FOLLOW_RANGE, 32.0)
				.add(Attributes.STEP_HEIGHT, 1.0);
	}

	/** 0 while free, rising to 1 as the host is taken over. */
	public float progress() {
		return entityData.get(PROGRESS);
	}

	public float hostWidth() {
		return entityData.get(HOST_WIDTH);
	}

	public float hostHeight() {
		return entityData.get(HOST_HEIGHT);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(PROGRESS, 0.0F);
		builder.define(HOST_WIDTH, 1.0F);
		builder.define(HOST_HEIGHT, 1.0F);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, true));
	}

	@Override
	public boolean shouldBeSaved() {
		return false;
	}

	@Override
	public boolean removeWhenFarAway(double distance) {
		return progress() == 0.0F && super.removeWhenFarAway(distance);
	}

	@Override
	public boolean onClimbable() {
		return horizontalCollision || super.onClimbable();
	}

	@Override
	public boolean isPickable() {
		// Once grown in, hits should land on the host instead.
		return progress() < 1.0F && super.isPickable();
	}

	@Override
	public boolean isPushable() {
		return progress() == 0.0F;
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		return progress() < 1.0F && super.hurtServer(level, source, amount);
	}

	private Set<Mob> takenHosts(ServerLevel level) {
		Set<Mob> taken = new HashSet<>();
		for (ParasiteEntity other : level.getEntitiesOfClass(ParasiteEntity.class, getBoundingBox().inflate(32))) {
			if (other.host != null) taken.add(other.host);
		}
		return taken;
	}

	private static boolean canInfect(Mob mob, Set<Mob> taken) {
		// Bosses and this mod's own creatures are immune.
		return mob.isAlive() && !taken.contains(mob) && mob.getMaxHealth() <= 150.0F
				&& !(mob instanceof ParasiteEntity) && !(mob instanceof HollowEntity) && !(mob instanceof MutantEntity);
	}

	private void latch(ServerLevel level, Mob mob) {
		host = mob;
		entityData.set(HOST_WIDTH, mob.getBbWidth());
		entityData.set(HOST_HEIGHT, mob.getBbHeight());
		entityData.set(PROGRESS, 0.01F);
		noPhysics = true;
		setNoGravity(true);
		setTarget(null);
		getNavigation().stop();
		play(level, Nightmare.SQUELCH, 1.2F);
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		if (level.getDifficulty() == Difficulty.PEACEFUL) {
			discard();
			return;
		}
		if (host != null) {
			controlHost(level);
			return;
		}
		if (getDeltaMovement().horizontalDistanceSqr() > 0.002 && tickCount % 14 == 0) play(level, Nightmare.SKITTER, 1.4F);

		if (tickCount % 10 == 0 || (prey != null && !prey.isAlive())) {
			Set<Mob> taken = takenHosts(level);
			Mob best = null;
			for (Mob mob : level.getEntitiesOfClass(Mob.class, getBoundingBox().inflate(20), m -> canInfect(m, taken))) {
				if (best == null || distanceToSqr(mob) < distanceToSqr(best)) best = mob;
			}
			prey = best;
		}

		if (prey instanceof Mob mob && mob.isAlive()) {
			setTarget(null);
			getNavigation().moveTo(mob, 1.2);
			double reach = mob.getBbWidth() * 0.5 + 1.2;
			if (distanceToSqr(mob) < reach * reach && canInfect(mob, takenHosts(level))) latch(level, mob);
		} else {
			// No mobs left to take: hunt players the ordinary way.
			ServerPlayer player = null;
			for (ServerPlayer candidate : level.players()) {
				if (!candidate.isCreative() && !candidate.isSpectator() && candidate.isAlive() && distanceToSqr(candidate) < 24 * 24) {
					player = candidate;
				}
			}
			setTarget(player);
		}
	}

	private void controlHost(ServerLevel level) {
		if (!host.isAlive() || host.isRemoved()) {
			level.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.5, getZ(), 30, 0.3, 0.4, 0.3, 0.08);
			play(level, Nightmare.SQUELCH, 0.6F);
			discard();
			return;
		}
		float progress = progress();
		if (progress < 1.0F) {
			// Riding the head: the victim convulses while the change spreads.
			setPos(host.getX(), host.getY(), host.getZ());
			host.getNavigation().stop();
			host.setPos(host.getX() + (random.nextDouble() - 0.5) * 0.12, host.getY(), host.getZ() + (random.nextDouble() - 0.5) * 0.12);
			level.sendParticles(ParticleTypes.CRIMSON_SPORE, host.getX(), host.getY() + host.getBbHeight(), host.getZ(), 6, 0.3, 0.2, 0.3, 0.0);
			if (tickCount % 20 == 0) play(level, Nightmare.SQUELCH, 0.8F + progress * 0.6F);
			entityData.set(PROGRESS, Math.min(1.0F, progress + 1.0F / TAKEOVER_TICKS));
			if (progress() >= 1.0F) {
				play(level, Nightmare.CHITTER, 0.7F);
				host.addEffect(new MobEffectInstance(MobEffects.STRENGTH, -1, 0), this);
			}
		} else {
			setPos(host.getX(), host.getY(), host.getZ());
			rampage(level);
			if (tickCount % 60 == 0) play(level, Nightmare.CHITTER, 0.5F + random.nextFloat() * 0.4F);
		}
		setDeltaMovement(0, 0, 0);
		setYRot(host.yBodyRot);
		setYBodyRot(host.yBodyRot);
	}

	/** The infected mob hunts everything that is not infected, like in a zombie film. */
	private void rampage(ServerLevel level) {
		if (tickCount % 10 != 0) return;
		Set<Mob> taken = takenHosts(level);
		LivingEntity victim = null;
		for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class, host.getBoundingBox().inflate(16))) {
			boolean valid = other instanceof Mob mob ? mob != host && canInfect(mob, taken)
					: other instanceof ServerPlayer player && !player.isCreative() && !player.isSpectator() && player.isAlive();
			if (valid && (victim == null || host.distanceToSqr(other) < host.distanceToSqr(victim))) victim = other;
		}
		if (victim == null) return;

		host.setTarget(victim);
		host.getNavigation().moveTo(victim, 1.4);
		double reach = host.getBbWidth() * 0.5 + victim.getBbWidth() * 0.5 + 1.0;
		if (tickCount % 20 == 0 && host.distanceToSqr(victim) < reach * reach) {
			victim.hurtServer(level, damageSources().mobAttack(host), 4.0F);
			// A bite spreads the infection to other mobs, never to players.
			int total = level.getEntitiesOfClass(ParasiteEntity.class, getBoundingBox().inflate(48)).size();
			if (victim instanceof Mob bitten && bitten.isAlive() && total < MAX_NEARBY) {
				ParasiteEntity child = Nightmare.PARASITE.spawn(level, bitten.blockPosition(), EntitySpawnReason.EVENT);
				if (child != null) child.latch(level, bitten);
			}
		}
	}

	private void play(ServerLevel level, SoundEvent event, float pitch) {
		level.playSound(null, getX(), getY(), getZ(), event, SoundSource.HOSTILE, 0.8F, pitch);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return Nightmare.CHITTER;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return Nightmare.SQUELCH;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return Nightmare.SQUELCH;
	}
}
