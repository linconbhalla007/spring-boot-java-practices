package com.example.test_api_project.may_2025;

import java.util.concurrent.atomic.AtomicInteger;

public class FixedRateLimiter {
    public static void main(String[] args) throws InterruptedException {
        FixedWindowRateLimiter limiter = new FixedWindowRateLimiter(5, 80); // 5 requests per 10 sec

        for (int i = 1; i <= 10; i++) {
            boolean allowed = limiter.allowRequest();
            System.out.println("Request " + i + ": " + (allowed ? "Allowed" : "Blocked"));
            Thread.sleep(1000); // Simulate 1 request per second
        }

    }
}

class FixedWindowRateLimiter{
    private final int maxRequest;
    private final long windowZSizeInMillS;
    private long windowStart;
    private AtomicInteger counter;

    public FixedWindowRateLimiter(int maxRequest, long windowZSizeInMillS) {
        this.maxRequest = maxRequest;
        this.windowZSizeInMillS = windowZSizeInMillS*1000l;//20
        this.windowStart = System.currentTimeMillis();//00;
        this.counter = new AtomicInteger(0);
    }

    public synchronized boolean allowRequest(){
        long currentTime = System.currentTimeMillis();

        if(currentTime-windowStart >=windowZSizeInMillS){
            windowStart = currentTime;
            counter.set(0);
        }

        if(counter.get()<maxRequest){
            counter.incrementAndGet();
            return true;
        }
        return false;
    }
}
