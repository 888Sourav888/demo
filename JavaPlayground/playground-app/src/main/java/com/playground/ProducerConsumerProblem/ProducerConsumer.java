package com.playground.ProducerConsumerProblem;
import java.util.* ;
public class ProducerConsumer {
    int capacity ; 
    Queue<Integer> queue  ; 
    public ProducerConsumer(int capacity){
        this.capacity = capacity ; 
        this.queue = new LinkedList<Integer>() ; 
    }

    public  void produce() throws InterruptedException{
        int i = 0  ; 
        while(true){
            synchronized(this){
                if(queue.size() == capacity){
                    try {
                        wait() ; 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                else{
                    int item = new Random().nextInt(100) ; 
                    queue.add(item) ; 
                    System.out.println("Produced : " + item) ; 
                    notifyAll() ; 

                }
            }
            Thread.sleep(500) ; 
            
        }
    }

    public void consume(){
     
        while(true){
            synchronized(this){
                if(queue.size() == 0){
                    try {
                        wait() ; 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                else{
                    int item = queue.poll() ; 
                    System.out.println("Consumed : " + item) ; 
                    notifyAll() ; 
                }
            }
            
        }
    }
}
