package autorun.mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.minecraft.text.Text;

import static net.minecraft.client.option.KeyBinding.*;


public class AutoRunClient implements ClientModInitializer {
    private static KeyBinding autoSprintKey;
    private boolean isEnabled = false;

    @Override
    public void onInitializeClient() {
        autoSprintKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.autosprint.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                "AutoSprint"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (autoSprintKey.wasPressed()) {
                isEnabled = !isEnabled;

                if (!isEnabled) {
                    client.options.forwardKey.setPressed(false);
                    client.options.sprintKey.setPressed(false);
                }
                client.inGameHud.setOverlayMessage(
                        Text.translatable(isEnabled ? "message.autosprint.enabled" : "message.autosprint.disabled"),
                        true
                );
            }

            if (isEnabled && client.player != null && client.currentScreen == null) {
                client.options.forwardKey.setPressed(true);
                client.options.sprintKey.setPressed(true);
            }
        });

    }
}
