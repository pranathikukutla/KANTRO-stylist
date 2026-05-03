package com.example.smartdoclibrary.controller;

import org.springframework.web.bind.annotation.*;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;
import java.util.Map;

@RestController
@RequestMapping("/api/monitor")
@CrossOrigin("*")

public class MonitoringController {

    @GetMapping("/system")
    public Map<String,Object> getSystemMetrics(){

        MemoryMXBean mem = ManagementFactory.getMemoryMXBean();
        ThreadMXBean threads = ManagementFactory.getThreadMXBean();

        Runtime rt = Runtime.getRuntime();

        long usedMB = (rt.totalMemory() - rt.freeMemory())/(1024*1024);
        long maxMB = rt.maxMemory()/(1024*1024);

        return Map.of(

                "memory", Map.of(
                        "usedMB", usedMB,
                        "maxMB", maxMB
                ),

                "threads", Map.of(
                        "activeThreads", threads.getThreadCount(),
                        "peakThreads", threads.getPeakThreadCount()
                )

        );

    }
}