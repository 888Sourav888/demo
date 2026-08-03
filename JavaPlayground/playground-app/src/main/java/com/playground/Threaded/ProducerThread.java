package com.playground.Threaded;

import com.playground.Threaded.CommonDataStore.CommonStaticData;

import lombok.Synchronized;

public class ProducerThread extends Thread {
    @Override
    public void run(){

        for(int i = 0; i < 10; i++) {
            synchronized(CommonStaticData.queue) {
                CommonStaticData.queue.add("item " + i);  
                System.out.println("Producer produced item " + i);
                CommonStaticData.queue.notifyAll();             // notify waiting consumers
            } // release lock immediately
            try {
                Thread.sleep(1000);            // sleep outside lock
            } catch(InterruptedException e) {}
        }
        
    }
}
