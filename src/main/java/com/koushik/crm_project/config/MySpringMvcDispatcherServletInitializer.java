package com.koushik.crm_project.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class MySpringMvcDispatcherServletInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        // No root config classes for our project... only servlet config classes
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        // This is our main Spring configuration class
        return new Class[] { DemoAppConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        // Map all requests to our dispatcher servlet
        return new String[] { "/" };
    }
}