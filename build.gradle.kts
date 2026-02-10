plugins {
    kotlin("jvm") version "2.3.0"
    kotlin("plugin.spring") version "2.3.0"
    id("org.springframework.boot") version "4.0.2"
    id("io.spring.dependency-management") version "1.1.7"
    kotlin("plugin.jpa") version "2.3.0"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "demo"

tasks.bootJar {
    destinationDirectory.set(file("$rootDir/out"))
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
//    implementation("org.springframework.boot:spring-boot-starter-security")
//    implementation("org.springframework.boot:spring-boot-starter-security-oauth2-client")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
    compileOnly("org.projectlombok:lombok")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    runtimeOnly("com.mysql:mysql-connector-j")
    annotationProcessor("org.projectlombok:lombok")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testImplementation("org.springframework.boot:spring-boot-starter-jdbc-test")
//    testImplementation("org.springframework.boot:spring-boot-starter-security-oauth2-client-test")
//    testImplementation("org.springframework.boot:spring-boot-starter-security-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}

tasks.withType<Test> {
    useJUnitPlatform()
}

val frontendDir = "$projectDir/frontend"
val isWindows = System.getProperty("os.name").lowercase().contains("windows")
sourceSets {
    main {
        resources {
            srcDirs("${projectDir}/src/main/resources")
        }
    }
}

tasks.processResources {
    dependsOn("copyReactBuildFiles")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.register<Exec>("npmAuditFix") {
    group = BasePlugin.BUILD_GROUP
    workingDir = file(frontendDir)
    inputs.dir(frontendDir)

    commandLine(
        if (isWindows) listOf("npm.cmd", "audit", "fix")
        else listOf("npm", "audit", "fix")
    )
}

tasks.register<Exec>("installReact") {
    group = BasePlugin.BUILD_GROUP
    dependsOn("npmAuditFix")
    workingDir = file(frontendDir)
    inputs.dir(frontendDir)

    commandLine(
        if (isWindows) listOf("npm.cmd", "install")
        else listOf("npm", "install")
    )
}

tasks.register<Exec>("buildReact") {
    group = BasePlugin.BUILD_GROUP
    dependsOn("installReact")
    workingDir = file(frontendDir)
    inputs.dir(frontendDir)

    commandLine(
        if (isWindows) listOf("npm.cmd", "run", "build")
        else listOf("npm", "run", "build")
    )
}

tasks.register<Copy>("copyReactBuildFiles") {
    dependsOn("buildReact")
    from("$frontendDir/dist")
    into("${projectDir}/src/main/resources/static")
}