package com.example.dashboard;

import java.lang.management.ManagementFactory;
import java.time.Instant;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatsController {

    public record MonthSales(String month, int amount) {
    }

    public record Stats(
            int users,
            int orders,
            int revenue,
            List<MonthSales> sales,
            long uptimeSeconds,
            long usedMemoryMb,
            String javaVersion,
            String serverTime) {
    }

    @GetMapping("/api/stats")
    public Stats stats() {
        List<MonthSales> sales = List.of(
                new MonthSales("Jan", 1200),
                new MonthSales("Fév", 1850),
                new MonthSales("Mar", 1500),
                new MonthSales("Avr", 2300),
                new MonthSales("Mai", 2100),
                new MonthSales("Juin", 2800));

        int revenue = sales.stream().mapToInt(MonthSales::amount).sum();
        long uptime = ManagementFactory.getRuntimeMXBean().getUptime() / 1000;
        Runtime runtime = Runtime.getRuntime();
        long usedMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);

        return new Stats(248, 1360, revenue, sales, uptime, usedMb,
                System.getProperty("java.version"), Instant.now().toString());
    }
}
