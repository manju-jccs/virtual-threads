package com.manju.sec01;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import java.time.Duration;

public class Task {
    private static Logger log = LoggerFactory.getLogger(Task.class);

    public static void ioIntensive(int i) {
        try {
            log.info("Starting IO task {}",i);
            Thread.sleep(Duration.ofSeconds(10));
            log.info("Ending IO Task {}",i);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
