package com.xueshu.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:8080")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/index.html");
        registry.addViewController("/wanted").setViewName("forward:/wanted.html");
        registry.addViewController("/messages").setViewName("forward:/messages.html");
        registry.addViewController("/profile").setViewName("forward:/profile.html");
        registry.addViewController("/publish").setViewName("forward:/publish.html");
        registry.addViewController("/publish_wanted").setViewName("forward:/publish_wanted.html");
        registry.addViewController("/book_detail").setViewName("forward:/book_detail.html");
        registry.addViewController("/xueshu_auth").setViewName("forward:/xueshu_auth.html");
    }
}
