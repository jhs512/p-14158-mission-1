plugins {
    java // 마이그레이션 중에는 .java 파일이 남아있으므로 java 플러그인을 유지한다.
    kotlin("jvm") version "2.2.20" // 코틀린 소스(.kt)를 JVM 바이트코드로 컴파일한다.
    kotlin("plugin.spring") version "2.2.20" // all-open: @Component/@Service/@Configuration 클래스를 자동으로 open 처리
    kotlin("plugin.jpa") version "2.2.20" // no-arg: @Entity/@MappedSuperclass 에 기본 생성자를 자동 생성
    id("org.springframework.boot") version "4.0.6"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com"
version = "0.0.1-SNAPSHOT"
description = "p-14158-1"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

kotlin {
    jvmToolchain(25) // 컴파일러는 JDK 25 로 실행한다.
    compilerOptions {
        // 코틀린 2.2.20 이 지원하는 최대 바이트코드 타겟은 24 이므로 24 로 고정한다.
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_24
    }
}

// 자바도 코틀린과 동일한 바이트코드 버전(24)으로 산출물을 맞춘다.
// (JDK 25 로 컴파일하되 --release 24 로 낮춰 뽑는다.)
tasks.withType<JavaCompile> {
    options.release = 24
}

// @Entity/@MappedSuperclass 는 Hibernate 가 지연로딩(lazy) 프록시를 만들기 위해
// 클래스를 상속(open) 할 수 있어야 한다. plugin.spring 은 스프링 빈만 열어주므로
// 엔티티 계열 애노테이션은 여기서 별도로 open 대상에 추가한다.
allOpen {
    annotation("jakarta.persistence.Entity")
    annotation("jakarta.persistence.MappedSuperclass")
    annotation("jakarta.persistence.Embeddable")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-h2console")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    // 스프링 프레임워크가 코틀린 클래스의 파라미터/프로퍼티를 리플렉션으로 읽으려면 필요하다.
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    runtimeOnly("com.h2database:h2")

    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
