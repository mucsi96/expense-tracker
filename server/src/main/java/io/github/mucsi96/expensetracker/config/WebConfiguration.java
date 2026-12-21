package io.github.mucsi96.expensetracker.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.github.mucsi96.expensetracker.controller.ExpenseController;

/**
 * Serves the public controllers under /api. The spring-app chart routes only
 * /api to the server, so everything outside it (actuator) stays cluster-internal.
 */
@Configuration
public class WebConfiguration implements WebMvcConfigurer {

  public static final String API_PREFIX = "/api";

  @Override
  public void configurePathMatch(PathMatchConfigurer configurer) {
    configurer.addPathPrefix(API_PREFIX,
        HandlerTypePredicate.forBasePackageClass(ExpenseController.class));
  }
}
