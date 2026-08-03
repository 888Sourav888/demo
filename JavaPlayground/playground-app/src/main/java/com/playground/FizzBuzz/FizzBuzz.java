package com.playground.FizzBuzz;

import java.util.concurrent.Semaphore;

public class FizzBuzz {
    
    int number = 1 ; 
    int limit ; 

    Semaphore numberSemaphore = new Semaphore(1) ; 
    Semaphore fizzSemaphore = new Semaphore(0) ; 
    Semaphore buzzSemaphore = new Semaphore(0) ; 
    Semaphore fizzBuzzSemaphore = new Semaphore(0) ; 


    public FizzBuzz(int n){
        this.limit = n ;  
    }

    public void fizz() throws InterruptedException{
       while(true){
            fizzSemaphore.acquire(); 
            
            if(this.number > limit ){
                releaseAllLocks() ; 
                break ; 
            }
            
            System.out.print("Fizz ") ; 
            this.number++ ; 
            lockOrchestration();
        }
    }
    public void buzz() throws InterruptedException{
        while(true){
            buzzSemaphore.acquire();
            
            if(this.number > limit ){
                releaseAllLocks() ; 
                break ; 
            }

            System.out.print("Buzz ") ; 
            this.number++ ; 
            lockOrchestration();
        }
      
    }
    public void fizzBuzz() throws InterruptedException{
        while(true){
            fizzBuzzSemaphore.acquire();
            
            if(this.number > limit ){
                releaseAllLocks() ; 
                break ; 
            }

            System.out.print("FizzBuzz ") ; 
            this.number++ ; 
            lockOrchestration();
        }
     
    }
    public void number() throws InterruptedException{
        while(true){
            
            numberSemaphore.acquire();

            if(this.number > limit ){
                releaseAllLocks() ; 
                break ; 
            }

            System.out.print(this.number + " ") ; 
            this.number++ ; 

            lockOrchestration() ; 
        }        
    }

    void releaseAllLocks(){
        if(numberSemaphore.availablePermits() == 0) numberSemaphore.release();
        if(fizzBuzzSemaphore.availablePermits() == 0) fizzBuzzSemaphore.release();
        if(fizzSemaphore.availablePermits() == 0) fizzSemaphore.release();
        if(buzzSemaphore.availablePermits() == 0) buzzSemaphore.release();
    }

    void lockOrchestration(){
        if(this.number % 3 == 0 && this.number % 5 == 0) fizzBuzzSemaphore.release();
        else if(this.number % 3 == 0) fizzSemaphore.release();
        else if(this.number % 5 == 0) buzzSemaphore.release() ; 
        else numberSemaphore.release();
    }
}
