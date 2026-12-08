//? if neoforge {
/*package com.deathmotion.marlowcrystal.loader.neoforge;

import com.deathmotion.marlowcrystal.Log;
import com.deathmotion.marlowcrystal.MarlowCrystal;
import com.deathmotion.marlowcrystal.loader.LoaderAccess;
import com.deathmotion.marlowcrystal.update.PublishedBuild;
import com.deathmotion.marlowcrystal.update.ReleaseChannel;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.VersionChecker;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforgespi.language.IModInfo;
import org.apache.maven.artifact.versioning.ComparableVersion;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

public final class NeoForgeLoaderAccess implements LoaderAccess {

    private static VersionChecker.CheckResult checkResult(@Nullable PublishedBuild update) {
        if (update == null) {
            return new VersionChecker.CheckResult(VersionChecker.Status.UP_TO_DATE, null, Map.of(), null);
        }

        VersionChecker.Status status = update.channel() == ReleaseChannel.RELEASE
                ? VersionChecker.Status.OUTDATED
                : VersionChecker.Status.BETA_OUTDATED;
        return new VersionChecker.CheckResult(status, new ComparableVersion(update.version().toDisplayString()),
                Map.of(), update.downloadUrl());
    }

    @Override
    public Path configDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public Optional<String> minecraftVersion() {
        return ModList.get()
                .getModContainerById("minecraft")
                .map(container -> container.getModInfo().getVersion().toString());
    }

    // NeoForge only fills its mod list from the update JSON a mod declares, which cannot follow the update source or
    // experimental builds settings. Its results table is a private field that NeoForge 26.4 moved and renamed, so a
    // NeoForge that moves it again must only cost the update badge, not crash the settings screen as it saves.
    @Override
    @SuppressWarnings("unchecked")
    public void showUpdate(@Nullable PublishedBuild update) {
        try {
            Field field = VersionChecker.class.getDeclaredField("RESULTS");
            field.setAccessible(true);
            Map<IModInfo, VersionChecker.CheckResult> results = (Map<IModInfo, VersionChecker.CheckResult>) field.get(null);
            ModList.get().getModContainerById(MarlowCrystal.MOD_ID)
                    .ifPresent(container -> results.put(container.getModInfo(), checkResult(update)));
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            Log.warn("Could not show the update check in the mod list: " + e.getMessage());
        }
    }
}
*///?}
