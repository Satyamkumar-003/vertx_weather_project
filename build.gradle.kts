import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.api.tasks.testing.logging.TestLogEvent.*

plugins {
  java
  application
  id("com.gradleup.shadow") version "9.2.2"
}

group = "com.satyam"
version = "1.0.0-SNAPSHOT"

repositories {
  mavenCentral()
}

val vertxVersion = "4.2.1"
val junitJupiterVersion = "5.9.1"

val mainVerticleName = "com.satyam.weather_app.MainVerticle"
val launcherClassName = "io.vertx.core.Launcher"

val watchForChange = "src/**/*"
val doOnChange = "${projectDir}/gradlew classes"

application {
  mainClass.set(launcherClassName)
}

dependencies {
  // Vert.x BOM
  implementation(platform("io.vertx:vertx-stack-depchain:$vertxVersion"))

  // Core Vert.x
  implementation("io.vertx:vertx-core")
  implementation("io.vertx:vertx-web")
  implementation("io.vertx:vertx-web-client")

  //dagger dependencies
  implementation("com.google.dagger:dagger:2.50")

  annotationProcessor("com.google.dagger:dagger-compiler:2.50")


  implementation("com.fasterxml.jackson.core:jackson-databind:2.13.5")
 //loging dependencies
  implementation("org.slf4j:slf4j-api:2.0.9")

  implementation("ch.qos.logback:logback-classic:1.4.11")

  //reactive dependencies for single flatmap
  // Change these lines:
  implementation("io.vertx:vertx-rx-java3:${vertxVersion}")
//  implementation("io.vertx:vertx-sql-client-rxjava3:${vertxVersion}")
//  implementation("io.vertx:vertx-web-client-rxjava3:${vertxVersion}")




  // MySQL Reactive Client (MANDATORY)
  implementation("io.vertx:vertx-mysql-client")

  // Metrics (OPTIONAL BUT EXPECTED)
  implementation("io.vertx:vertx-micrometer-metrics")

  // Testing
  testImplementation("io.vertx:vertx-junit5")
  testImplementation("org.junit.jupiter:junit-jupiter:$junitJupiterVersion")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")

  testImplementation("org.junit.jupiter:junit-jupiter:5.10.1")

  testImplementation("org.mockito:mockito-core:5.8.0")
  testImplementation("org.mockito:mockito-junit-jupiter:5.8.0")


}

java {
  sourceCompatibility = JavaVersion.VERSION_11
  targetCompatibility = JavaVersion.VERSION_11
}

tasks.withType<ShadowJar> {
  archiveClassifier.set("fat")
  manifest {
    attributes(mapOf("Main-Verticle" to mainVerticleName))
  }
  mergeServiceFiles()
}

tasks.withType<Test> {
  useJUnitPlatform()
  testLogging {
    events = setOf(PASSED, SKIPPED, FAILED)
  }
}

tasks.withType<JavaExec> {
  args = listOf(
    "run",
    mainVerticleName,
    "--redeploy=$watchForChange",
    "--launcher-class=$launcherClassName",
    "--on-redeploy=$doOnChange"
  )
}

tasks.withType<JavaCompile> {
  options.annotationProcessorPath = configurations.annotationProcessor.get()
}

tasks.test {
  useJUnitPlatform()
}
