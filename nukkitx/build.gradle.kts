import java.net.HttpURLConnection
import java.net.URL

// The official PowerNukkitX maven repository (repo.powernukkitx.org) is not reliably reachable
// from CI, and the jitpack build is broken, so the server API is fetched from the GitHub release
// asset instead (github.com is always reachable). The jar is used compile-only: it is provided by
// the server at runtime and is not bundled into the plugin.
val pnxVersion = "3.0.8"
val pnxServerJar = layout.buildDirectory.file("pnx/powernukkitx-$pnxVersion.jar")

val downloadPnxServer by tasks.registering {
    description = "Downloads the PowerNukkitX server jar (compile-only API)."
    val target = pnxServerJar.get().asFile
    outputs.file(target)
    onlyIf { !target.exists() || target.length() <= 0L }
    doLast {
        target.parentFile.mkdirs()
        val url = URL("https://github.com/PowerNukkitX/PowerNukkitX/releases/download/$pnxVersion/powernukkitx.jar")
        val connection = (url.openConnection() as HttpURLConnection)
        connection.setRequestProperty("User-Agent", "Chunky-Gradle")
        connection.instanceFollowRedirects = true
        connection.inputStream.use { input ->
            target.outputStream().use { output -> input.copyTo(output) }
        }
        check(target.length() > 0L) { "Downloaded PowerNukkitX jar is empty: $target" }
    }
}

dependencies {
    compileOnly(files(pnxServerJar).builtBy(downloadPnxServer))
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
