package me.lbenavides.modularms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;
import org.springframework.modulith.docs.Documenter.DiagramOptions;

@SpringBootTest
class ModularmsApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void verifyModularStructure() {
        ApplicationModules modules = ApplicationModules.of(ModularmsApplication.class);
        modules.verify();

        new Documenter(modules)
                .writeDocumentation()
                .writeModulesAsPlantUml()
                .writeIndividualModulesAsPlantUml();
    }


}
