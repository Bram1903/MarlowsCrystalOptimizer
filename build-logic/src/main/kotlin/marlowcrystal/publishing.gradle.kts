package marlowcrystal

import marlowcrystal.build.isFabric
import marlowcrystal.build.loader
import marlowcrystal.build.loaderName
import marlowcrystal.build.modJarFile
import marlowcrystal.build.releaseDefaults
import marlowcrystal.build.requiredJava
import marlowcrystal.build.stonecutterList
import marlowcrystal.build.stonecutterProperty
import marlowcrystal.build.stonecutterPropertyOrNull
import me.modmuss50.mpp.PublishModTask

plugins {
    id("me.modmuss50.mod-publish-plugin")
}

val releaseTargets = stonecutterList("mod", "mc_releases")

require(releaseTargets.isNotEmpty()) {
    "mod.mc_releases is missing for ${project.name} in stonecutter.properties.toml"
}

val hasYacl = stonecutterPropertyOrNull("deps.yacl") != null

tasks.withType<PublishModTask>().configureEach {
    dependsOn(rootProject.tasks.named("checkPublishSecrets"), rootProject.tasks.named("checkReleaseCommit"))
}

publishMods {
    releaseDefaults(project, stonecutterProperty("mod.version"))
    file = modJarFile
    version = providers.provider { project.version.toString() }
    displayName = "${stonecutterProperty("mod.name")} ${stonecutterProperty("mod.version")} for ${loaderName(loader)} ${stonecutterProperty("mod.mc_range")}"
    modLoaders.add(loader)

    modrinth {
        accessToken = providers.environmentVariable("MCO_MODRINTH_TOKEN")
        projectId = "ozpC8eDC"
        minecraftVersions.addAll(releaseTargets)
        // Unset, Modrinth silently takes whatever the project page says.
        environment = CLIENT_ONLY
        if (isFabric) {
            requires("fabric-api")
            optional("modmenu")
        }
        if (hasYacl) optional("yacl")
        optional("cloth-config")
    }

    curseforge {
        accessToken = providers.environmentVariable("MCO_CURSEFORGE_TOKEN")
        projectId = "1554587"
        // The plugin cannot link an uploaded CurseForge file without it.
        projectSlug = "marlow-crystal-optimizer"
        minecraftVersions.addAll(releaseTargets)
        client = true
        server = false
        javaVersions.add(requiredJava)
        if (isFabric) {
            requires("fabric-api")
            optional("modmenu")
        }
        if (hasYacl) optional("yacl")
        optional("cloth-config")
    }

    github {
        accessToken = providers.environmentVariable("MCO_GITHUB_TOKEN")
        parent(rootProject.tasks.named("publishGithub"))
    }
}
