import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
    kotlin("plugin.jpa") version "2.4.21"
    kotlin("kapt") version "2.4.21"
}

group = "org.denys.hudymov"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

val openapiVersion = "3.2.1"
val mapStructVersion = "1.6.3"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-flyway")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-security-oauth2-resource-server")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:$openapiVersion")
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
    implementation("org.mapstruct:mapstruct:$mapStructVersion")
    kapt("org.mapstruct:mapstruct-processor:$mapStructVersion")
    runtimeOnly("org.postgresql:postgresql")
    testImplementation("org.springframework.boot:spring-boot-starter-actuator-test")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testImplementation("org.springframework.boot:spring-boot-starter-flyway-test")
    testImplementation("org.springframework.boot:spring-boot-starter-security-oauth2-resource-server-test")
    testImplementation("org.springframework.boot:spring-boot-starter-security-test")
    testImplementation("org.springframework.boot:spring-boot-starter-validation-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xemit-jvm-type-annotations")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

abstract class GenerateMigrationTask : DefaultTask() {
    @get:Input
    abstract val desc: Property<String>

    @get:OutputDirectory
    abstract val migrationDir: DirectoryProperty

    @TaskAction
    fun createMigration() {
        val rawDesc = desc.orNull?.takeIf { it.isNotBlank() }
            ?: throw GradleException("Missing description. Usage: ./gradlew genmig -Pdesc=addProductTable")

        val timestamp = ZonedDateTime.now(ZoneOffset.UTC)
            .format(DateTimeFormatter.ofPattern("uuuuMMddHHmmss"))

        val snakeDesc = rawDesc
            .replace(Regex("([a-z0-9])([A-Z])"), "$1_$2")
            .replace(Regex("[^a-zA-Z0-9]+"), "_")
            .trim('_')
            .lowercase()

        val dir = migrationDir.get().asFile.apply { mkdirs() }
        val file = dir.resolve("V${timestamp}__${snakeDesc}.sql")

        if (file.createNewFile()) {
            println("Created migration: ${file.relativeTo(project.projectDir)}")
        } else {
            throw GradleException("File already exists: ${file.name}")
        }
    }
}

tasks.register<GenerateMigrationTask>("genmig") {
    group = "database"
    description = "Generates a new Flyway SQL migration file"
    desc.set(providers.gradleProperty("desc"))
    migrationDir.set(layout.projectDirectory.dir("src/main/resources/db/migration"))
}
