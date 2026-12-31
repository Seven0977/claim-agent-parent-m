package com.claim.bootstrap;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BootstrapArchitectureTest {

    @Test
    void onlyBootstrapDeclaresSpringBootApplication() {
        JavaClasses classes = new ClassFileImporter().importPackages("com.claim");
        long count = classes.stream()
                .filter(javaClass -> javaClass.isAnnotatedWith(SpringBootApplication.class))
                .count();
        assertEquals(1, count);
        assertEquals(ClaimBootstrapApplication.class.getName(),
                classes.stream()
                        .filter(javaClass -> javaClass.isAnnotatedWith(SpringBootApplication.class))
                        .findFirst()
                        .orElseThrow()
                        .getName());
    }
}
