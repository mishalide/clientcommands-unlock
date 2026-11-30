package ccunlock.test;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Joins the local test server, checks preconditions, runs gated commands, then quits. */
public class TestHarness implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("CCUNLOCK-TEST");
    private static final Identifier OPT_IN = Identifier.fromNamespaceAndPath("clientcommands", "opt_in");
    private int ticks = -1;
    private int idleTicks = 0;

    @Override
    public void onInitializeClient() {
        LOG.info("ccunlock loaded: {}", FabricLoader.getInstance().isModLoaded("ccunlock"));
        ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> ticks = 0);
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(Minecraft mc) {
        if (ticks < 0) {
            if (++idleTicks == 100) {
                LOG.info("Connecting to 127.0.0.1:25599");
                ConnectScreen.startConnecting(new TitleScreen(), mc, ServerAddress.parseString("127.0.0.1:25599"),
                    new ServerData("test", "127.0.0.1:25599", ServerData.Type.OTHER), false, null);
            }
            if (idleTicks > 20 * 180) {
                LOG.error("Never joined the server; giving up");
                mc.stop();
            }
            return;
        }
        ticks++;
        if (ticks == 60 && mc.player != null) {
            boolean optedIn = ClientPlayNetworking.getSendable().contains(OPT_IN);
            boolean op = mc.player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);
            LOG.info("PRECONDITION server opted in = {}, player is op = {}", optedIn, op);
            LOG.info("RUNNING /cfindblock minecraft:bedrock");
            mc.player.connection.sendCommand("cfindblock minecraft:bedrock");
        }
        if (ticks == 160 && mc.player != null) {
            LOG.info("RUNNING /careastats ~-2 ~-5 ~-2 ~2 ~ ~2");
            mc.player.connection.sendCommand("careastats ~-2 ~-5 ~-2 ~2 ~ ~2");
        }
        if (ticks == 260) {
            LOG.info("DONE, stopping client");
            mc.stop();
        }
    }
}
