package one.ggsky.alternativeauth;

import net.fabricmc.api.DedicatedServerModInitializer;
import one.ggsky.alternativeauth.config.AlternativeAuthConfigManager;
import one.ggsky.alternativeauth.logger.AlternativeAuthLoggerManager;
import one.ggsky.alternativeauth.util.AlternativeAuthUtils;

public class AlternativeAuthentication implements DedicatedServerModInitializer {
	@Override
	public void onInitializeServer() {
		AlternativeAuthConfigManager.loadConfig();
        AlternativeAuthLoggerManager.configureLogger(AlternativeAuthConfigManager.getConfig().isDebugModeEnabled());

		AlternativeAuthLoggerManager.getLogger().info("Alternative Authentication is now powering your Minecraft server! \uD83D\uDD10");

		if (AlternativeAuthUtils.isNoChatReportsLoaded()) {
			AlternativeAuthLoggerManager.getLogger().info("No Chat Reports detected. Alternative Auth will not override chat validation (NCR will handle it).");
		} else if (AlternativeAuthConfigManager.getConfig().isDisableChatValidation()) {
			AlternativeAuthLoggerManager.getLogger().info("Chat validation bypass is ENABLED. Players with third-party auth can join without No Chat Reports.");
		}
	}
}