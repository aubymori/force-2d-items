package aubymori.force2ditems.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.ItemRenderer;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin extends EntityRenderer {
	@Unique private boolean wasFancyGraphics;

	@Inject(
		method = "Lnet/minecraft/client/render/entity/ItemRenderer;render(Lnet/minecraft/entity/ItemEntity;IIFFFF)V",
		at = @At("HEAD")
	)
	private void f2di$makeItem2D(ItemEntity itemEntity, int i, int j, float f, float g, float h, float k, CallbackInfo ci) {
		this.wasFancyGraphics = this.dispatcher.options.fancyGraphics;
		this.dispatcher.options.fancyGraphics = false;
	}

	@Inject(
		method = "Lnet/minecraft/client/render/entity/ItemRenderer;render(Lnet/minecraft/entity/ItemEntity;IIFFFF)V",
		at = @At("RETURN")
	)
	private void f2di$revertFancyFlag(ItemEntity itemEntity, int i, int j, float f, float g, float h, float k, CallbackInfo ci) {
		this.dispatcher.options.fancyGraphics = this.wasFancyGraphics;
	}
}
