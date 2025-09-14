plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	id("org.springframework.boot") version "3.4.9"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "cz.dev.prudkytomas"
version = "0.0.1-SNAPSHOT"
description = "Productivity app for tracking tasks and habits"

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
	implementation("org.springframework.boot:spring-boot-starter-data-mongodb")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testImplementation("org.mockito:mockito-core:5.19.0")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}

val testRuntimeClasspathForAgent by configurations.creating {
	isCanBeResolved = true
	extendsFrom(configurations.testImplementation.get())
}

tasks.test {
	useJUnitPlatform()
	jvmArgs("--add-opens", "java.base/java.lang=ALL-UNNAMED")

	doFirst {
		val mockitoJar = testRuntimeClasspathForAgent
			.resolve()
			.firstOrNull { file -> file.name.startsWith("mockito-core") }

		if (mockitoJar != null) {
			jvmArgs("-javaagent:${mockitoJar.absolutePath}")
		}
	}
}