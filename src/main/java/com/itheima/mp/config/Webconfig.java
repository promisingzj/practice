package com.itheima.mp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class Webconfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")   // 允许跨域请求的路径
//                .allowedOrigins("http://127.0.0.1:5173");  // 允许的源
                .allowedOrigins("*");  // 允许的源

    }
}
