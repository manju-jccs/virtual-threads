package com.manju.sec01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo
{

    private static final int MAX_PLATFORM_THREAD = 10;
    private static final int MAX_VIRTUAL_THREAD = 200000;

    public static void main(String args[]) throws InterruptedException {
        platformThreadDemo4();
    }

    private static void platformThreadDemo1()
    {
        for(int i=0; i<MAX_PLATFORM_THREAD; i++)
        {
            int j = i;
            Thread thread = new Thread(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    private static void platformThreadDemo2()
    {
        var builder = Thread.ofPlatform().name("manju",1);
        for(int i=0; i<MAX_PLATFORM_THREAD; i++)
        {
            int j = i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    private static void platformThreadDemo3() throws InterruptedException {
        var latch = new CountDownLatch(MAX_PLATFORM_THREAD);
        var builder = Thread.ofPlatform().daemon().name("daemon",1);
        for(int i=0; i<MAX_PLATFORM_THREAD; i++)
        {
            int j = i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }

    private static void platformThreadDemo4() throws InterruptedException {
        var latch = new CountDownLatch(MAX_VIRTUAL_THREAD);
        var builder = Thread.ofVirtual().name("manju-virtual",1);
        for(int i=0; i<MAX_VIRTUAL_THREAD; i++)
        {
            int j = i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }
}
