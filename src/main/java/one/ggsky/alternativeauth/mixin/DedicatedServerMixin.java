package one.ggsky.alternativeauth.mixin;

import net.minecraft.server.dedicated.DedicatedServer;
import one.ggsky.alternativeauth.config.AlternativeAuthConfig;
import one.ggsky.alternativeauth.config.AlternativeAuthConfigManager;
import one.ggsky.alternativeauth.util.AlternativeAuthUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DedicatedServer.class)
public class DedicatedServerMixin {
    @Unique
    private static final AlternativeAuthConfig CONFIG = AlternativeAuthConfigManager.getConfig();

    @Inject(
            at = @At("HEAD"),
            method = "enforceSecureProfile",
            cancellable = true
    )
    private void onEnforceSecureProfile(CallbackInfoReturnable<Boolean> cir) {
        // If NRC exists, let them use enforceSecureProfile
        if (AlternativeAuthUtils.isNoChatReportsLoaded()) {
            return;
        }

        if (CONFIG.isDisableChatValidation()) {
            cir.setReturnValue(false);
        }
    }
}