public class TabulationDp{
    //this is bottom up approach , the first few values acts as the basement for the other values
    public static void main(String[] args){
        int n=7;
        int[] dp=new int[n+1];
        dp[0]=0; dp[1]=1;
        System.out.print(tabDp(n,dp));
    }
    public static int tabDp(int n,int[] dp){
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}