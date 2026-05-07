package com.example.demo.scheduler;

import com.example.demo.service.UserService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class UserScheduler {

    private final UserService userService;

    public UserScheduler(UserService userService) {
        this.userService = userService;
    }

    // Print User Count Every 100 Seconds
    @Scheduled(fixedRate = 200000)
    public void printUserCount() {
        long count = userService.countUsers();
       // System.out.println("👥 Total Users in DB: " + count);
    }

    // Runs every 20 seconds (fixed frequency)
    // FixedRate - Runs every X seconds, no matter what
    @Scheduled(fixedRate = 20000)
    public void runEvery5Seconds() {

        //System.out.println("📢 Running every 20 seconds: " + System.currentTimeMillis());
    }

    // Runs 10 seconds after previous method finishes
    // FixedDelay - Wait X seconds after finishing work
    @Scheduled(fixedDelay = 10000)
    public void run5SecondsAfterFinish() {
        //System.out.println("⏳ Running 10 seconds after finishing: " + System.currentTimeMillis());
    }

    // Runs every minute using cron (optional)
    @Scheduled(cron = "0 * * * * *")
    public void runEveryMinuteCron() {
        //System.out.println("🕒 Running every 1 min via CRON: " + System.currentTimeMillis());
    }

    @Scheduled(cron = "0 0 8 * * MON")
    public void runEveryMondayAt8AM() {
       // System.out.println("Task executed at 8 AM every Monday");
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void runDailyAtMidnight() {
       // System.out.println("Task executed at midnight every day");
    }

    @Scheduled(cron = "0 0 9 * * MON-FRI")
    public void runEveryWeekday9AM() {
       // System.out.println("Business hours start job");
    }
}


/*
📘 Developer Explanation

🔹 fixedRate

Scheduler starts a new execution every X milliseconds,
Regardless of whether the previous execution finished.
Timer starts from the start time of the last run.

Used for:

Heartbeat checks
Frequent polling
Fixed-frequency tasks

🔹 fixedDelay

Scheduler waits X milliseconds AFTER the last execution finishes.
Timer starts after completion.

Used for:

Tasks that must NOT overlap
Tasks that depend on completion
Email sending, batch processing


💼 Interview-Ready Explanation
fixedRate schedules tasks at a constant interval measured from the start of the previous execution,
meaning tasks may overlap if execution time exceeds the interval.

fixedDelay schedules tasks with a constant delay measured from the completion of the previous execution,
ensuring tasks never overlap.

fixedRate = fixed frequency
fixedDelay = wait after finish


💼 Interview-Ready Definition

A CRON expression in Spring Boot is a 6-field scheduling pattern
(seconds, minutes, hours, day of month, month, day of week) that defines when a scheduled task should run.

It supports special characters like *, -, ?, /, and
allows highly flexible scheduling like hourly, daily, weekly, monthly, or custom intervals.
 */