package one.ggsky.alternativeauth.mixin;

import net.minecraft.network.protocol.game.ServerboundChatSessionUpdatePacket;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import one.ggsky.alternativeauth.config.AlternativeAuthConfig;
import one.ggsky.alternativeauth.config.AlternativeAuthConfigManager;
import one.ggsky.alternativeauth.logger.AlternativeAuthLogger;
import one.ggsky.alternativeauth.logger.AlternativeAuthLoggerManager;
import one.ggsky.alternativeauth.util.AlternativeAuthUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public class ChatSessionUpdateMixin {
    @Unique
    private static final AlternativeAuthLogger LOGGER = AlternativeAuthLoggerManager.getLogger();

    @Unique
    private static final AlternativeAuthConfig CONFIG = AlternativeAuthConfigManager.getConfig();

    @Inject(
            at = @At("HEAD"),
            method = "handleChatSessionUpdate",
            cancellable = true
    )
    private void onHandleChatSessionUpdate(ServerboundChatSessionUpdatePacket packet, CallbackInfo ci) {
        // If NRC exists, let them control the validation system
        if (AlternativeAuthUtils.isNoChatReportsLoaded()) {
            return;
        }

        if (CONFIG.isDisableChatValidation()) {
            LOGGER.debug("Cancelling chat session update to prevent profile key validation kick (config enabled)");
            ci.cancel();
        }
    }
}