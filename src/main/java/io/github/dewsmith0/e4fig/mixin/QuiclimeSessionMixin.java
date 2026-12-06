package io.github.dewsmith0.e4fig.mixin;

import io.github.dewsmith0.e4fig.E4Fig;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "link.e4mc.QuiclimeSession$2$1", remap = false)
public class QuiclimeSessionMixin {
    @ModifyVariable(method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Llink/e4mc/QuiclimeSession$ControlMessageCodec$ControlMessage;)V", at = @At("STORE"), name = "domain")
    public synchronized String e4fig$doTheThing(String domain) {
        Minecraft.getInstance().execute(() -> {
//            E4Fig.LOGGER.info("Domain: {}", domain);
            E4Fig.domain = domain;
        });
        return domain;
    }
}
