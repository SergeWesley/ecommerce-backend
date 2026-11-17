package fr.univlille.sra1.groupeD.promotion_services;

import org.springframework.stereotype.Component;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.library.Architectures.onionArchitecture;

@AnalyzeClasses(
        packages = "fr.univlille.sra1.groupeD.promotion_services",
        importOptions = ImportOption.DoNotIncludeTests.class
)
public class HexagonalArchitectureTest {

    @ArchTest
    ArchRule hexagonal = onionArchitecture()
            .domainModels("fr.univlille.sra1.groupeD.promotion_services.domain.model..")
            .domainServices("fr.univlille.sra1.groupeD.promotion_services.domain.service..",
                            "fr.univlille.sra1.groupeD.promotion_services.domain.port..")
            .applicationServices("fr.univlille.sra1.groupeD.promotion_services.application..")
            .adapter("controller", "fr.univlille.sra1.groupeD.promotion_services.adapter.controller..")
            .adapter("messaging", "fr.univlille.sra1.groupeD.promotion_services.adapter.messaging..")
            .adapter("repository", "fr.univlille.sra1.groupeD.promotion_services.adapter.repository..")
            .adapter("client", "fr.univlille.sra1.groupeD.promotion_services.adapter.client..");

    @ArchTest
    ArchRule domainShouldNotDependOnSpring = classes()
            .that().resideInAPackage("fr.univlille.sra1.groupeD.promotion_services.domain..")
            .should().notBeMetaAnnotatedWith(Component.class)
            .allowEmptyShould(true);
}
