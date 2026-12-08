package com.deathmotion.marlowcrystal.integration;

import com.deathmotion.marlowcrystal.Log;
import com.deathmotion.marlowcrystal.integration.cloth.ClothSettingsScreen;
//? if >=1.20.2 {
import com.deathmotion.marlowcrystal.integration.yacl.YaclSettingsScreen;
//?}
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public final class SettingsScreens {

    //? if >=1.20.2 {
    private static final String YACL = "yet_another_config_lib_v3";
    //?}

    //? if fabric {
    private static final String CLOTH_CONFIG = "cloth-config";
    //?} else {
    /*private static final String CLOTH_CONFIG = "cloth_config";
    *///?}

    private SettingsScreens() {
    }

    public static @Nullable UnaryOperator<Screen> find(Predicate<String> isModLoaded) {
        List<Library> installed = new ArrayList<>();
        //? if >=1.20.2 {
        if (isModLoaded.test(YACL)) {
            installed.add(new Library("YetAnotherConfigLib", parent -> YaclSettingsScreen.create(parent)));
        }
        //?}
        if (isModLoaded.test(CLOTH_CONFIG)) {
            installed.add(new Library("Cloth Config", parent -> ClothSettingsScreen.create(parent)));
        }
        return installed.isEmpty() ? null : parent -> open(installed, parent);
    }

    // A library built for another Minecraft version can load fine and still lack what its screen calls.
    private static Screen open(List<Library> installed, Screen parent) {
        for (Library library : installed) {
            try {
                return library.screen().apply(parent);
            } catch (LinkageError | RuntimeException e) {
                Log.warn("Could not open the settings with " + library.name() + ": " + e);
            }
        }
        return parent;
    }

    private record Library(String name, UnaryOperator<Screen> screen) {
    }
}
