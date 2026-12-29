package org.arihans.ecom;

import org.arihans.ecom.service.CustomerService;
import org.arihans.ecom.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcomApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcomApplication.class, args);
    }

    @Bean
    CommandLineRunner check(ApplicationContext ctx) {
        System.out.println("Auto proxy creator: " + ctx.containsBean("org.springframework.aop.config.internalAutoProxyCreator"));
        System.out.println("Is proxy: " + org.springframework.aop.support.AopUtils.isAopProxy(ctx.getBean(CustomerService.class)));
        return args -> System.out.println("Service class: " + ctx.getBean(CustomerService.class).getClass());

    }

}
