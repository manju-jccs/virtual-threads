package com.manju.sec02;

import com.manju.util.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class Task {

    private static final Logger log = LoggerFactory.getLogger(Task.class);

    public static void execute(int i)
    {
        
    }

    public static void method1(int i)
    {

    }
    public static void method2(int i)
    {

    }
    public static void method3(int i)
    {
        CommonUtils.sleep(Duration.ofMillis(500));
        if(i == 4)
        {
            throw new IllegalArgumentException("Illegal Arguments Exception");
        }
    }

    public static long findFib(int i)
    {
        if(i < 2)
            return i;
        else
            return findFib(i-1) + findFib(i-2);
    }

    public static void cpuIntensiveTask(int i)
    {
        int j= i;
        log.info("Staring CPU Task:{}",Thread.currentThread());
        var timeTaken = CommonUtils.timer(() -> findFib(j));
        log.info("Ending CPU Task:{}, Time Taken:{}",Thread.currentThread(), timeTaken);

    }
}
