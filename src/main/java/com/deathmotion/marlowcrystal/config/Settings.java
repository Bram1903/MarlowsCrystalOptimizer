package com.deathmotion.marlowcrystal.config;

public final class Settings {

    private volatile UpdateSource updateSource = UpdateSource.MODRINTH;

    private volatile boolean experimentalBuilds;

    private volatile boolean keepRender;

    public UpdateSource getUpdateSource() {
        UpdateSource source = updateSource;
        return source != null ? source : UpdateSource.MODRINTH;
    }

    public void setUpdateSource(UpdateSource updateSource) {
        this.updateSource = updateSource;
    }

    public boolean isExperimentalBuilds() {
        return experimentalBuilds;
    }

    public void setExperimentalBuilds(boolean experimentalBuilds) {
        this.experimentalBuilds = experimentalBuilds;
    }

    public boolean isKeepRender() {
        return keepRender;
    }

    public void setKeepRender(boolean keepRender) {
        this.keepRender = keepRender;
    }
}
