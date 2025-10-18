package com.example.productapi.config;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.Dsl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PreDestroy;

@Configuration
public class AsyncHttpClientConfig {
    private AsyncHttpClient client;

    @Bean
    public AsyncHttpClient asyncHttpClient() {
        this.client = Dsl.asyncHttpClient();
        return this.client;
    }

    @PreDestroy
    public void close() {
        if (this.client != null) {
            try {
                this.client.close();
            } catch (Exception ignored) {}
        }
    }
}

