package com.example.test_api_project.may_2025.spring_p;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

public class CompletableFutureExample {



    public static void main(String[] args) {

        CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(()->{
            return "This is first call";
        });
        stringCompletableFuture.thenAccept(result -> System.out.println("Result is :" +result));

    }
}
