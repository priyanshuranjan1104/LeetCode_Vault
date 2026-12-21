class Solution {
    public long helper(int i,String s,long[] dp,long mod){
        if(i==s.length()){
            return 1L;
        }
        if(i>s.length()){
            return 0L;
        }
        if(dp[i]!=-1L){
            return dp[i];
        }
        long pickOne=0;
        long pickTwo=0;
        if(i+1<=s.length()){
            if(s.charAt(i)-'0'==0){
                pickOne=0L;
            }
            else if(s.charAt(i)=='*'){
                pickOne=9*helper(i+1,s,dp,mod);
            }
            else{
                pickOne=helper(i+1,s,dp,mod);
            }
        }
        if(i+2<=s.length()){
            int num=0;
            if(s.charAt(i)!='*' && s.charAt(i+1)!='*'){
                num=Integer.parseInt(s.substring(i,i+2));
            }
            if(s.charAt(i)=='*' && s.charAt(i+1)=='*'){
                pickTwo=15*helper(i+2,s,dp,mod);
            }
            else if(s.charAt(i)=='*' && s.charAt(i+1)-'0'>=0 && s.charAt(i+1)-'0'<=6){
                pickTwo=2*helper(i+2,s,dp,mod);
            }
            else if(s.charAt(i)=='*' && s.charAt(i+1)-'0'>=7 && s.charAt(i+1)-'0'<=9){
                pickTwo=1*helper(i+2,s,dp,mod);
            }
            else if(s.charAt(i)-'0'==1 && s.charAt(i+1)=='*'){ 
                pickTwo=9*helper(i+2,s,dp,mod);
            }
            else if(s.charAt(i)-'0'==2 && s.charAt(i+1)=='*'){
                pickTwo=6*helper(i+2,s,dp,mod);
            }
            else if(s.charAt(i)-'0'==0 && s.charAt(i+1)-'0'!=0){
                pickTwo=0L;
            }
            else if(s.charAt(i)-'0'>2 || (s.charAt(i)=='*') || s.charAt(i+1)=='*'){
                pickTwo=0L;
            }
            else if(num>=1 && num<=26){
                pickTwo=helper(i+2,s,dp,mod);
            }
        }
        return dp[i]=((pickOne+pickTwo)%mod);
    }
    public int numDecodings(String s) {
        long mod=(long)1e9+7;
        long[] dp=new long[s.length()];
        Arrays.fill(dp,-1L);
        return (int)helper(0,s,dp,mod);
    }
}