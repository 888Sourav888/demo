/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
 import java.util.Scanner;
class SegmentTree{
    int n ;
    int[] seg  ; 
    
    public SegmentTree(int n ){
        this.n = n ; 
        seg = new int[4*n] ; 
    } 
    
    public void build(int[] arr , int low , int high , int ind){
        //Base Case 
        if(low == high){
            seg[ind] = arr[low] ;  
            return ; 
        }
        
        //Recursive Case 
        int mid = low + (high - low) / 2 ; 
        build(arr , low , mid , 2*ind + 1  ) ; 
        build(arr , mid + 1 , high , 2*ind + 2 );
        
        seg[ind] = Math.min(seg[2*ind + 1 ] , seg[2*ind + 2]); 
    }
    
    public int query(int ind , int l , int r , int low , int high ){
        // no overlap
        if( r < low || l > high) return Integer.MAX_VALUE ; 
        
        // full overlap
        if(low >= l && high <= r) return seg[ind] ; 
        
        int mid = low + (high - low ) / 2;  
        
        int left = query(2*ind + 1 , l , r , low , mid  ) ; 
        int right = query(2*ind + 2 , l , r , mid + 1 , high) ; 
        
        return Math.min(left, right) ; 
        
    }
    
    public void update( int ind , int low , int high , int i , int val){
        if(low == high){
            seg[ind] = val ; 
            return ; 
        }
        
        int mid = low + (high - low ) / 2 ;
        
        if(i <= mid){
            update(2*ind + 1 , low , mid , i , val) ;    
        }
        else{
            update(2*ind + 2 , mid + 1 , high , i , val );
        }
        
        seg[ind] = Math.min(seg[2*ind + 1 ], seg[2*ind + 2 ] ) ; 
    }
}
public class Main
{
	public static void main(String[] args) {
		
		
		
		
		Scanner scanner = new Scanner(System.in) ; 
		
		int N = scanner.nextInt() ; 
		
		SegmentTree s = new SegmentTree(N) ; 
		
		int[] arr = new int[N] ; 
		
		for(int i = 0 ; i < N ; i++){
		    arr[i] = scanner.nextInt() ; 
		}
		
		s.build(arr , 0, N - 1 , 0 ) ; 
		
		int queries = scanner.nextInt() ; 
		
		for(int i = 0 ; i < queries ; i++){
		    int type = scanner.nextInt() ; 
		    
		    if(type == 1 ){
		        int l = scanner.nextInt() ; 
		        int r = scanner.nextInt() ; 
		        
		        System.out.println("Query output :" + s.query(0 , l , r , 0 , N - 1)) ; 
		    }
		    else if(type == 2){
		        int ind = scanner.nextInt() ; 
		        int value = scanner.nextInt() ; 
		        
		
		        s.update( 0 ,  0 , N-1 ,  ind ,value) ; 
		    }
		}
		
		
	}
}