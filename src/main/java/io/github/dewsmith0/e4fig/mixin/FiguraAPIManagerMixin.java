package io.github.dewsmith0.e4fig.mixin;

import io.github.dewsmith0.e4fig.config.Config;
import io.github.dewsmith0.e4fig.lua.E4FigAPI;
import org.figuramc.figura.lua.FiguraAPIManager;
import org.figuramc.figura.lua.FiguraLuaRuntime;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@Mixin(value = FiguraAPIManager.class, remap = false)
public class FiguraAPIManagerMixin {
    @Shadow
    @Final
    public static Set<Class<?>> WHITELISTED_CLASSES;

    @Shadow
    @Final
    public static Map<String, Function<FiguraLuaRuntime, Object>> API_GETTERS;

    static {
        WHITELISTED_CLASSES.add(E4FigAPI.class);
        API_GETTERS.put("e4fig", r -> (r.owner.isHost && Config.E4FIG_ENABLED.value )? new E4FigAPI(r) : null);

    }
}
