package de.redstoner_zockt.rz_api.common.mixin;

import de.redstoner_zockt.rz_api.common.event.custom.ClientRuntimeEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void callStartEvent(GameConfig pGameConfig, CallbackInfo ci) {
        ClientRuntimeEvents.ON_SART.invoker().onEvent((Minecraft) (Object) this);
    }

    @Inject(method = "close", at = @At("RETURN"))
    private void callEndEvent(CallbackInfo ci) {
        ClientRuntimeEvents.ON_CLOSE.invoker().onEvent((Minecraft) (Object) this);
    }
}
