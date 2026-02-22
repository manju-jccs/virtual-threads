package com.manju.sec02;

import com.manju.util.CommonUtils;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CpuIntensiveTask {

    private static final Logger log = LoggerFactory.getLogger(CpuIntensiveTask.class);

    public static void main(String args[])
    {
       log.info("Time Taken:{}",CommonUtils.timer(() -> Task.findFib(48)));
    }
}
