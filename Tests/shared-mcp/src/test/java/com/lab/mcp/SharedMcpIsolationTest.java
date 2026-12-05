package com.lab.mcp;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("shared-mcp isolation")
class SharedMcpIsolationTest {

  @Test
  @DisplayName("should not depend on product com.ai packages")
  void shouldNotDependOnProductPackages() {
    noClasses()
        .that()
        .resideInAPackage("com.lab.mcp..")
        .should()
        .dependOnClassesThat()
        .resideInAPackage("com.ai..")
        .check(new ClassFileImporter().importPackages("com.lab.mcp"));
  }
}
