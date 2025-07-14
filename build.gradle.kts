plugins {
    kotlin("jvm")
}

group = "org.bug.kotlin"
version = "1.0-SNAPSHOT"

dependencies {
//    testImplementation("org.springframework.boot:spring-boot-starter-test:3.5.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    implementation("io.github.oshai:kotlin-logging-jvm:7.0.13")
    testImplementation("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.2.0")
    testImplementation("io.gitlab.arturbosch.detekt:detekt-test-utils:1.23.8")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("io.mockk:mockk:1.14.6")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    implementation(kotlin("stdlib-jdk8"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.12.2")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}