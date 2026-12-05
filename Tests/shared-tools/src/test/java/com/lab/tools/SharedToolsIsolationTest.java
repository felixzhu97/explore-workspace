package com.lab.tools;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("shared-tools isolation")
class SharedToolsIsolationTest {

  @Test
  @DisplayName("should not depend on product com.ai packages")
  void shouldNotDependOnProductPackages() {
    noClasses()
        .that()
        .resideInAPackage("com.lab.tools..")
        .should()
        .dependOnClassesThat()
        .resideInAPackage("com.ai..")
        .check(new ClassFileImporter().importPackages("com.lab.tools"));
  }
}
