plugins {
    kotlin("jvm") version "2.4.21"
    id("net.typho.typho_publish") version "1.0.5"
}

group = "net.typho"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://typho.net/maven")
}

dependencies {
    api("org.ow2.asm:asm:9.11.1")
    api("org.ow2.asm:asm-tree:9.11.1")
    api("org.ow2.asm:asm-util:9.11.1")
    api("net.typho:standard_util:1.2.3")
    api("net.typho:asm_util:1.4.0")
}

kotlin {
    jvmToolchain(21)
}