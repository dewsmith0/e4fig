package io.github.dewsmith0.e4fig.config;

import org.figuramc.figura.config.ConfigManager;
import org.figuramc.figura.config.ConfigType;

public class Config {
    public static final ConfigType.Category CATEGORY = new ConfigType.Category("e4fig");

    public static final ConfigType.BoolConfig E4FIG_ENABLED;
    static {
        E4FIG_ENABLED = new ConfigType.BoolConfig("e4fig_enabled", CATEGORY,true);
    }

    public static void initialize() {
        ConfigManager.REGISTRY.add(E4FIG_ENABLED);
    }
}