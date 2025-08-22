package com.example;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Task1 {
    static int i = 0;
    static void main(){
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable everySecond = new Runnable() {
            public void run(){
                i++;
                System.out.println(i + " c");
            }
        };
        Runnable everyFiveSeconds = new Runnable() {
            public void run(){
                System.out.println("Минуло 5 секунд");
            }
        };
        
        scheduler.scheduleAtFixedRate(
            everySecond,
            1,
            1,
            TimeUnit.SECONDS
        );
        scheduler.scheduleAtFixedRate(
            everyFiveSeconds,
            5,
            5,
            TimeUnit.SECONDS
        );
    }
}
