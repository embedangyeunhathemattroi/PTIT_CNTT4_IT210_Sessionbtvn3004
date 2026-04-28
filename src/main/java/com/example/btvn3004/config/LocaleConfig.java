package com.example.btvn3004.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.i18n.*;

import java.util.Locale;

@Configuration
public class LocaleConfig implements WebMvcConfigurer {

   // lưu ngôn ngữ vào session
   @Bean
   public LocaleResolver localeResolver() {
      SessionLocaleResolver resolver = new SessionLocaleResolver();
      resolver.setDefaultLocale(new Locale("vi"));
      return resolver;
   }

   // bắt param ?lang=
   @Bean
   public LocaleChangeInterceptor interceptor() {
      LocaleChangeInterceptor i = new LocaleChangeInterceptor();
      i.setParamName("lang");
      return i;
   }

   // đăng ký interceptor
   @Override
   public void addInterceptors(InterceptorRegistry registry) {
      registry.addInterceptor(interceptor());
   }
}