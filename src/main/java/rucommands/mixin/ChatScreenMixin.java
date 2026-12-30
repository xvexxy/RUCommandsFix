package rucommands.mixin;

import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import rucommands.Fix;

@Mixin(value = class_408.class, remap = false)
public abstract class ChatScreenMixin {
    @ModifyVariable(method = "method_44056(Ljava/lang/String;Z)V",
            at = @At("HEAD"), argsOnly = true, ordinal = 0, remap = false, require = 1)
    private String rucommandsfix$fixInput(String message) {
        return Fix.fixInput(message);
    }
}
