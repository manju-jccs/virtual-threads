package com.manju.sec02;

import java.util.concurrent.CountDownLatch;

public class CpuTaskDemo {

    private static final int THREAD_COUNT = Runtime.getRuntime().availableProcessors()*3;

    public static void main(String args[]) throws InterruptedException {
        demo(Thread.ofPlatform());
    }

    private static void demo(Thread.Builder builder) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);
        for (int i = 0; i < THREAD_COUNT; i++) {
            int j=i;
            builder.start(() -> {
                Task.cpuIntensiveTask(45);
                latch.countDown();
            });
        }
        latch.await();
    }
}
