package com.restaurant.btth.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class WebInit implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
        context.register(WebConfig.class);

        context.scan("com.restaurant.btth");

        DispatcherServlet dispatcherServlet = new DispatcherServlet(context);
        var servletRegistration = servletContext.addServlet("dispatcherServlet", dispatcherServlet);
        servletRegistration.addMapping("/");

        servletRegistration.setMultipartConfig(new jakarta.servlet.MultipartConfigElement(
                null,
                10485760,
                10485760,
                0
        ));
    }
}

