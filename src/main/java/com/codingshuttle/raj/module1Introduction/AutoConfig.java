package com.codingshuttle.raj.module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AutoConfig {

    @Bean
    //@Scope("prototype")
    PaymentService paymentService(){
        return new PaymentService();
    }

}
