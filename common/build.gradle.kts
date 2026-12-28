repositories {
    maven("https://libraries.minecraft.net")
}

dependencies {
    compileOnly(libs.gson)
    compileOnly(libs.brigadier)
    testImplementation(libs.junit)
    testImplementation(libs.gson)
    implementation(project(":chunky-nbt"))
}

tasks {
    // Java 21 bytecode so this module can be consumed by Java 21 platforms (e.g. PowerNukkitX).
    withType<JavaCompile> {
        options.release.set(21)
    }
    javadoc {
        setDestinationDir(rootProject.projectDir.resolve("docs/chunky/javadoc"))
        include("org/popcraft/chunky/api/**")
        exclude("org/popcraft/chunky/api/ChunkyAPIImpl.java")
    }
}
