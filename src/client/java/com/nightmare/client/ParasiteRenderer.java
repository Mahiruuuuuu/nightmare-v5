package com.nightmare.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

import com.nightmare.Nightmare;
import com.nightmare.ParasiteEntity;

public class ParasiteRenderer extends MobRenderer<ParasiteEntity, ParasiteState, ParasiteModel> {
	private static final Identifier TEXTURE = Nightmare.id("textures/entity/parasite.png");

	public ParasiteRenderer(EntityRendererProvider.Context context) {
		super(context, new ParasiteModel(context.bakeLayer(NightmareClient.PARASITE_LAYER)), 0.25F);
		RenderType eyes = RenderTypes.eyes(Nightmare.id("textures/entity/parasite_eyes.png"));
		this.addLayer(new EyesLayer<ParasiteState, ParasiteModel>(this) {
			@Override
			public RenderType renderType() {
				return eyes;
			}
		});
	}

	@Override
	public ParasiteState createRenderState() {
		return new ParasiteState();
	}

	@Override
	public void extractRenderState(ParasiteEntity entity, ParasiteState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.progress = entity.progress();
		state.hostWidth = entity.hostWidth();
		state.hostHeight = entity.hostHeight();
	}

	@Override
	public Identifier getTextureLocation(ParasiteState state) {
		return TEXTURE;
	}
}
