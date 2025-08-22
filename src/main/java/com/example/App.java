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
            Task2.main(15);
        } catch (InterruptedException | ExecutionException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public static void main( String[] args )
    {
        // Task1.main();
        testTask2();
    }
}
