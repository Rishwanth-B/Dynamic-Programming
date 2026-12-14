import java.util.*;
public class Fibonacci{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       int[] arr=new int[n+1];
       Arrays.fill(arr,-1);
       System.out.print(fibDp(n,arr));
    }
    public static int fibDp(int n,int[] arr){
        if(n<=1)return n;
        if(arr[n]!=-1)return arr[n];
        return arr[n]=fibDp(n-1,arr)+fibDp(n-2,arr);
    }
}