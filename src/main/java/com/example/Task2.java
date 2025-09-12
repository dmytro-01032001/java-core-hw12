package com.example;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

public class Task2 {
    static ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
    static volatile int n;
    static boolean fizz(int i){
        if(i%3 == 0 && i%5 != 0){
            queue.offer("fizz");
            return true;
        }
        return false;
    }
    static boolean buzz(int i){
        if(i%3 != 0 && i%5 == 0){
            queue.offer("buzz");
            return true;
        }
        return false;
    }
    static boolean fizzBuzz(int i){
        if(i%3 == 0 && i%5 == 0){
            queue.offer("fizzbuzz");
            return true;
        }
        return false;
    }
    static void number(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            String number = queue.poll();
            if (sb.length() > 0) sb.append(", ");
            sb.append(number);
        }
        System.out.println(sb.toString());
    }
    
    static void fizzAndBuzz(int n) throws InterruptedException, ExecutionException{
        Task2.n = n;

        ThreadPoolExecutor exec = (ThreadPoolExecutor) Executors.newFixedThreadPool(3);

        Thread threadD = new Thread(() -> number());

        try{

            for(int i = 1; i < n + 1; i++){
                final int ii = i;
                Future<Boolean> fA = exec.submit(() -> fizz(ii));
                Future<Boolean> fB = exec.submit(() -> buzz(ii));
                Future<Boolean> fC = exec.submit(() -> fizzBuzz(ii));
                ArrayList<Boolean> results = new ArrayList<>();
                results.add(fA.get());
                results.add(fB.get());
                results.add(fC.get());
                if(results.stream().allMatch(r -> !r)){
                    queue.offer(String.valueOf(i));
                }
    
            }
        } finally {
            exec.shutdown();
        }

        threadD.start();
        threadD.join();

    }

    public static void main(String[] args) {
        System.out.println("Use fizzAndBuzz method!");
    }
}
