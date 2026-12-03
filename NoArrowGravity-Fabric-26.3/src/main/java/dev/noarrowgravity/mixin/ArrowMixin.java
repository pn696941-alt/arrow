package dev.noarrowgravity.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Disables vanilla gravity for standard and tipped arrow entities only.
 * Spectral arrows, tridents, and other projectiles remain unchanged.
 */
@Mixin(Arrow.class)
public abstract class ArrowMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void noarrowgravity$disableArrowGravity(CallbackInfo ci) {
        ((Entity) (Object) this).setNoGravity(true);
    }
}
