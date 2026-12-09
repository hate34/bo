package com.charcustom.mixin;

import com.charcustom.interaction.PillagerBehaviorHandler;
import net.minecraft.entity.mob.PillagerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PillagerEntity.class)
public class PillagerEntityMixin {

	@Inject(method = "tick", at = @At("TAIL"))
	private void onTick(CallbackInfo ci) {
		PillagerEntity self = (PillagerEntity) (Object) this;
		PillagerBehaviorHandler.tick(self);
	}
}
