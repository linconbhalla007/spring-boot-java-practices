package com.example.test_api_project;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class MutualThreads {

    public static void main(String[] args) {
        ExecutorService executer = Executors.newFixedThreadPool(2);

        AtomicReference <String> sharedData =  new AtomicReference<>();

        CompletableFuture<Void> firstThredTask = CompletableFuture.runAsync(()->{
            System.out.println("Task--1");
            try {
                TimeUnit.SECONDS.sleep(1);
            }catch (Exception e){

            }
        },executer);

        CompletableFuture<Void> prduceeTask = CompletableFuture.runAsync(()->{
            System.out.println("Task--producer---");
            try {
                TimeUnit.SECONDS.sleep(1);
            }catch (Exception e){

            }
            String producerdata ="Prducer Datda produced by thred 1";
            sharedData.set(producerdata);
            System.out.println("Producer---prdouced it");
        },executer);

        CompletableFuture<Void> consumerTask = CompletableFuture.runAsync(()->{
            System.out.println("Task--Consumer---");

            String data =  sharedData.get();
            if(data!=null){
                System.out.println("Consumer---Data by conumer");
                System.out.println("prcessingDone");
            }else {
                System.out.println("Consumer---No Data Found");
            }
//
        },executer);

        consumerTask.join();
        executer.shutdown();

    }
}
