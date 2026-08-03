package com.playground.Threaded;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ThreadRunner  implements Runnable{
    String name ; 
    @Override
    public void run() {
        System.out.println("ThreadRunner is running with name:" + name);
    }
}
