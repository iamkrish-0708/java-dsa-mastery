package recursion;

import java.util.ArrayList;
import java.util.List;

// The Fibonacci sequence is a set of numbers where each term is the sum of the two preceding ones, starting with 0 and 1.
public class Fibonacci {

    static int fibonacci(int n){
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        int ans = fibonacci(n-1)+fibonacci(n-2);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(fibonacci(10));

    }
}
