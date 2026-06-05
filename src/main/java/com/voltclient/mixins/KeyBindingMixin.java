package com.voltclient.mixins;

import com.voltclient.hotbar.VoltHotbarOptimizer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyBinding.class)
public class KeyBindingMixin {

    @Inject(method = "setPressed", at = @At("HEAD"))
    private void onSetPressed(boolean pressed, CallbackInfo ci) {
        if (!pressed) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }

        KeyBinding self = (KeyBinding)(Object)this;
        String key = self.getTranslationKey();

        if (!key.startsWith("key.hotbar.")) {
            return;
        }

        try {
            int slot = Integer.parseInt(key.replace("key.hotbar.", "")) - 1;

            // Validate slot range
            if (slot < 0 || slot > 8) {
                return;
            }

            // INPUT: Only set target slot, never sync directly
            VoltHotbarOptimizer.setTargetSlot(slot);
        } catch (NumberFormatException e) {
            // Invalid key format, ignore
        }
    }
}
