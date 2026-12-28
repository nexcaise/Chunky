repositories {
    // PowerNukkitX official repository
    maven("https://repo.powernukkitx.org/releases")
}

dependencies {
    // PowerNukkitX server API (provided at runtime by the server itself)
    compileOnly(libs.powernukkitx.server)
    implementation(project(":chunky-common"))
}

tasks {
    // PowerNukkitX requires Java 21, so emit Java 21 bytecode even though the rest of the
    // repository is built with a newer toolchain.
    withType<JavaCompile> {
        options.release.set(21)
    }
    shadowJar {
        minimize {
            exclude(project(":chunky-common"))
        }
        archiveFileName.set("${project.property("artifactName")}-NukkitX-${project.version}.jar")
    }
}
