package com.playground.Threaded;

import javax.sql.CommonDataSource;

import com.playground.Threaded.CommonDataStore.CommonStaticData;

public class ConsumerThread extends Thread{
    int consumptionCount = 0;
    int consumptionLimit = 4 ; 
    String name ; 
    public ConsumerThread(String name){
        this.name = name ; 
    }
    @Override
    public void run(){
        while(consumptionCount < consumptionLimit) {
                synchronized(CommonStaticData.queue) {
                    while(CommonStaticData.queue.isEmpty()) {
                        try {
                            CommonStaticData.queue.wait();
                            Thread.sleep(1000); 
                        } catch (InterruptedException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }               // wait if nothing to consume
                    }
                    String item = CommonStaticData.queue.poll();     // consume item
                    System.out.println(name + " consumed: " + item);
                    consumptionCount++;
                }
        }   
    }
}
