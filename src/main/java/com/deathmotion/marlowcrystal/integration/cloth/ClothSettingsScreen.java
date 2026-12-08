package com.deathmotion.marlowcrystal.integration.cloth;

import com.deathmotion.marlowcrystal.MarlowCrystal;
import com.deathmotion.marlowcrystal.config.Settings;
import com.deathmotion.marlowcrystal.config.UpdateSource;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClothSettingsScreen {

    private ClothSettingsScreen() {
    }

    public static Screen create(Screen parent) {
        MarlowCrystal mod = MarlowCrystal.get();
        Settings settings = mod.settings();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(text("title"))
                .setSavingRunnable(mod::saveSettings);
        ConfigEntryBuilder entries = builder.entryBuilder();

        builder.getOrCreateCategory(text("category.crystals"))
                .addEntry(entries.startBooleanToggle(text("keep_render"), settings.isKeepRender())
                        .setDefaultValue(false)
                        .setTooltip(text("keep_render.description"))
                        .setSaveConsumer(settings::setKeepRender)
                        .build());

        builder.getOrCreateCategory(text("category.updates"))
                .addEntry(entries.startEnumSelector(text("update_source"), UpdateSource.class, settings.getUpdateSource())
                        .setDefaultValue(UpdateSource.MODRINTH)
                        .setEnumNameProvider(source -> Component.literal(((UpdateSource) source).displayName()))
                        .setTooltip(text("update_source.description"))
                        .setSaveConsumer(settings::setUpdateSource)
                        .build())
                .addEntry(entries.startBooleanToggle(text("experimental_builds"), settings.isExperimentalBuilds())
                        .setDefaultValue(false)
                        .setTooltip(text("experimental_builds.description"))
                        .setSaveConsumer(settings::setExperimentalBuilds)
                        .build());

        return builder.build();
    }

    private static Component text(String key) {
        return Component.translatable(MarlowCrystal.MOD_ID + ".config." + key);
    }
}
