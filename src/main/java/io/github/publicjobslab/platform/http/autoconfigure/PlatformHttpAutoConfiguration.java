package io.github.publicjobslab.platform.http.autoconfigure;

import io.github.publicjobslab.platform.http.error.SpringMvcExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.DispatcherServlet;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass(DispatcherServlet.class)
public final class PlatformHttpAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(SpringMvcExceptionHandler.class)
    SpringMvcExceptionHandler springMvcExceptionHandler() {
        return new SpringMvcExceptionHandler();
    }
}