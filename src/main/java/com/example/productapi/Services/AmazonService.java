package com.example.productapi.Services;

import org.asynchttpclient.AsyncHttpClient;
import org.asynchttpclient.Response;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class AmazonService {
    private static final String API_URL =
            "https://real-time-amazon-data.p.rapidapi.com/search?query=%s&page=1&country=US&sort_by=RELEVANCE&product_condition=ALL&is_prime=false&deals_and_discounts=NONE";
    private static final String API_KEY = "eda4cp153930jsn057a262c0038";
    private static final String API_HOST = "real-time-amazon-data.p.rapidapi.com";

    private final AsyncHttpClient client;

    public AmazonService(AsyncHttpClient client) {
        this.client = client;
    }

    public CompletableFuture<String> searchProducts(String query) {
        return client.prepareGet(String.format(API_URL, query))
                .addHeader("X-RapidAPI-Key", API_KEY)
                .addHeader("X-RapidAPI-Host", API_HOST)
                .execute()
                .toCompletableFuture()
                .thenApply(Response::getResponseBody);
    }
}
