plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation("org.flywaydb:flyway-core:13.13.0")
    implementation("org.flywaydb:flyway-database-postgresql:13.13.0")
    implementation("org.jooq:jooq-codegen:3.21.10")
    implementation("org.postgresql:postgresql:42.7.15")
}

gradlePlugin {
    plugins {
        register("coprogoJooqCodegen") {
            id = "coprogo.jooq-codegen"
            implementationClass = "tech.justdev.build.CoprogoJooqCodegenPlugin"
        }
    }
}
