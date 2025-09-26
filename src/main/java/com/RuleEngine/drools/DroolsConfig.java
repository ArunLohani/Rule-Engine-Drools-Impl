package com.RuleEngine.drools;



import org.kie.api.KieServices;
import org.kie.api.builder.*;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class DroolsConfig {

//    The KieServices class provides access to all the Kie build and runtime facilities.
//    It provides several factories, services, and utility methods
    private KieServices kieServices = KieServices.Factory.get();

//this is an in-memory file system provided by the framework.
// The following code provides the container to define the Drools resources
// like rules files and decision tables, programmatically:
    private KieFileSystem getKieFileSystem(){
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        kieFileSystem.write(ResourceFactory.newClassPathResource("rules/offer.drl"));

        return kieFileSystem;
    }


    @Bean
    public KieContainer getKieContainer(){

        System.out.println("Container is created .....");
        getKieRepository();
        KieBuilder kb = kieServices.newKieBuilder(getKieFileSystem() )  ;
        kb.buildAll();
        KieModule kieModule = kb.getKieModule();
        KieContainer kieContainer = kieServices.newKieContainer(kieModule.getReleaseId());

        return kieContainer;


    }

    private void getKieRepository(){

        final KieRepository kieRepository = kieServices.getRepository();

        kieRepository.addKieModule(new KieModule() {
            @Override
            public ReleaseId getReleaseId() {
                return kieRepository.getDefaultReleaseId();
            }
        });
    }

    @Bean
    public KieSession getKieSession() throws IOException
    {
        System.out.println("session created...");
        return getKieContainer().newKieSession();
    }
}
