package com.playground.ZeroEvenOdd;

public class ZeroEvenOdd {
    private int n;
    public int[] arr;
    private int ind;
    private int turn = 0; // 0 = zero, 1 = odd, 2 = even
 

    public ZeroEvenOdd(int n) {
        this.n = n;
        this.arr = new int[2 * n];
        for (int i = 0; i < 2 * n; i++) this.arr[i] = -1;
        this.ind = 0;
    }

    public void zero() throws InterruptedException {
        while (this.ind < 2 * n) {
            synchronized (this) {
                while (turn != 0 ) {
                    wait();
                }
            
                     
                if(this.ind >= 2*n ){
                    turn = (ind / 2) % 2 == 0 ? 1 : 2;
                    notifyAll(); 
                    break ; 
                }
                arr[this.ind++] = 0;

                // decide whose turn is next
       
                // next turn: odd if next index / 2 is odd, else even
                turn = (ind / 2) % 2 == 0 ? 1 : 2;
                notifyAll();
            }
        }
    }

    public void odd() throws InterruptedException {
        int i = 1;
        while (this.ind < 2 * n) {
            synchronized (this) {
                while (turn != 1 ) {
                    wait();
                }
              
                     
                if(this.ind >= 2*n ){
                    turn = 0;
                    notifyAll(); 
                    break ; 
                }
                arr[this.ind++] = i;
                i += 2;

            

                turn = 0; // zero always goes next
                notifyAll();
            }
        }
    }

    public void even() throws InterruptedException {
        int i = 2;
        while (this.ind < 2 * n) {
            synchronized (this) {
                while (turn != 2) {
                    wait();
                }
             
                if(this.ind >= 2*n ){
                    turn = 0 ;
                    notifyAll(); 
                    break ; 
                }
                arr[this.ind++] = i;
                i += 2;



                turn = 0; // zero always goes next
                notifyAll();
            }
        }
    }
}
