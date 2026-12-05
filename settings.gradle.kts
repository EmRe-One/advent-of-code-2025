rootProject.name = "Advent of Code 2025 in Kotlin"

val localKotlinUtils = file("../kotlin-utils")
if (localKotlinUtils.resolve("settings.gradle.kts").isFile) {
    includeBuild(localKotlinUtils) {
        dependencySubstitution {
            substitute(module("com.github.EmRe-One:Kotlin-Utils")).using(project(":"))
            substitute(module("tr.emreone:kotlin-utils")).using(project(":"))
        }
    }
}
