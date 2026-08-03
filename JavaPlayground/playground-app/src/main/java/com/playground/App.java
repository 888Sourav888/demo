package com.playground;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.playground.FizzBuzz.FizzBuzz;

public class App 
{
    public static void main( String[] args ) throws InterruptedException
    {
        int n = 15; 
        FizzBuzz fizzBuzz = new FizzBuzz(n) ; 
        ExecutorService executor = Executors.newFixedThreadPool(4) ; 
        
        executor.execute(() -> {
            try {
                fizzBuzz.fizz();
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

          executor.execute(() -> {
            try {
                fizzBuzz.buzz();
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

          executor.execute(() -> {
            try {
                fizzBuzz.fizzBuzz();
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });


          executor.execute(() -> {
            try {
                fizzBuzz.number();
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

        Thread.sleep(5000) ;
        
        executor.shutdownNow() ; 
    }
}
