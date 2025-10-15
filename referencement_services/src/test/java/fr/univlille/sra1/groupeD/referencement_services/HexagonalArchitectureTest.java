package fr.univlille.sra1.groupeD.referencement_services;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.library.Architectures.onionArchitecture;

import org.springframework.stereotype.Component;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "fr.univlille.sra1.groupeD.referencement_services", importOptions = ImportOption.DoNotIncludeTests.class)
public class HexagonalArchitectureTest {
	
	private static com.tngtech.archunit.base.DescribedPredicate<com.tngtech.archunit.core.domain.JavaClass> resideInAnyPackage(String... packages) {
        return com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAnyPackage(packages);
    }

    @ArchTest
    ArchRule hexagonal = onionArchitecture()
            .domainModels("fr.univlille.sra1.groupeD.referencement_services.domain.model")
            .domainServices("fr.univlille.sra1.groupeD.referencement_services.domain.service")
            .applicationServices("fr.univlille.sra1.groupeD.referencement_services.application..")
            .adapter("controller", "fr.univlille.sra1.groupeD.referencement_services.adapter.controller")
            .adapter("repository", "fr.univlille.sra1.groupeD.referencement_services.adapter.repository")
            .adapter("messaging", "fr.univlille.sra1.groupeD.referencement_services.adapter.messaging..")
            .ignoreDependency(
                    resideInAnyPackage("fr.univlille.sra1.groupeD.referencement_services.application.mapper.."),
                    resideInAnyPackage("fr.univlille.sra1.groupeD.referencement_services.domain..")
                )
                .ignoreDependency(
                    resideInAnyPackage("fr.univlille.sra1.groupeD.referencement_services.application.mapper..impl.."),
                    resideInAnyPackage("fr.univlille.sra1.groupeD.referencement_services.domain..")
                )
                .adapter("messaging", "fr.univlille.sra1.groupeD.referencement_services.adapter.messaging..");


             

    @ArchTest
    ArchRule domainShouldNotDependOnSpring = classes().that().resideInAPackage("fr.univlille.sra1.groupeD.referencement_services.domain..")
            .should().notBeMetaAnnotatedWith(Component.class);

}
