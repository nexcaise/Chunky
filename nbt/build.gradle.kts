dependencies {
    compileOnly(libs.lz4)
}

tasks {
    // Java 21 bytecode so this module can be consumed by Java 21 platforms (e.g. PowerNukkitX).
    withType<JavaCompile> {
        options.release.set(21)
    }
}
