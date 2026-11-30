package ccunlock.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * clientcommands gates /cfindblock, /careastats, /cfind, /cglow entities, /cgetdata entity, /cghostblock and
 * /cfindbiome behind ClientCommandHelper.requirePrivileges(), which throws unless the server opted in or the player
 * is opped. Returning at HEAD skips the check entirely.
 *
 * Targeted by name (@Pseudo) so this mod doesn't need clientcommands on its compile classpath.
 * Applies to clientcommands 2.16.4+; earlier 2.16.x had the method in server.ClientCommandsServer instead.
 */
@Pseudo
@Mixin(targets = "net.earthcomputer.clientcommands.command.ClientCommandHelper", remap = false)
public class ClientCommandHelperMixin {
    @Inject(method = "requirePrivileges", at = @At("HEAD"), cancellable = true)
    private static void ccunlock$skipPrivilegeCheck(CallbackInfo ci) {
        ci.cancel();
    }
}
