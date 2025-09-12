package com.example;

import java.util.concurrent.ExecutionException;

/**
 * Hello world!
 *
 */
public class App 
{
    static void testTask2(){
        try {
            Task2.fizzAndBuzz(15);
        } catch (InterruptedException | ExecutionException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void main( String[] args )
    {
        // Task1.main();
        testTask2();
    }
}
