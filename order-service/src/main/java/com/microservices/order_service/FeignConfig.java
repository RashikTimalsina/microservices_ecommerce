package com.microservices.order_service;

import feign.Client;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Configuration
public class FeignConfig {

    //using OkHttp as the Feign client as it supports all HTTP methods including PATCH
    @Bean
    public Client feignClient() {
        return new feign.okhttp.OkHttpClient(new OkHttpClient());
    }

}
