package com.aubanktransactions.util;


import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;

public class PeakResourceMonitor {

    private static final OperatingSystemMXBean OS =
            (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

    private long peakHeapMb = 0;
    private double peakCpu = 0;

    private long startTime;

    public void start() {
        startTime = System.currentTimeMillis();
    }

    public void sample() {
        // Heap
        Runtime rt = Runtime.getRuntime();
        long usedHeapMb =
                (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        peakHeapMb = Math.max(peakHeapMb, usedHeapMb);

        // CPU
        double cpu = OS.getProcessCpuLoad();
        if (cpu >= 0) {
            peakCpu = Math.max(peakCpu, cpu * 100);
        }
    }

    public void stopAndLog(String exportType) {
        long timeTakenMs = System.currentTimeMillis() - startTime;

        Runtime rt = Runtime.getRuntime();
        long maxHeapMb = rt.maxMemory() / (1024 * 1024);

        System.out.println("========== EXPORT METRICS ==========");
        System.out.println("Type              : " + exportType);
        System.out.println("Time Taken        : " + (timeTakenMs / 1000.0) + " sec");
        System.out.println("Peak CPU Usage    : " + String.format("%.2f", peakCpu) + " %");
        System.out.println("Peak Heap Used    : " + peakHeapMb + " MB");
        System.out.println("JVM Max Heap      : " + maxHeapMb + " MB");
        System.out.println("====================================");
    }
}
