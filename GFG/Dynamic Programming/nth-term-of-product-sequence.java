class Solution {
    public int findNthTerm(int n, int[] arr) {
        // code here
        int k = arr.length;
        long [] res = new long [n+1];
        long prod = 1;
        if(n < k){
            return (int)(arr[n] % 1000000007);
        }
        for(int i=0; i<k; i++){
            res[i] = (long)arr[i];
            prod =(prod * res[i]) % 1000000007;
        }
        
        for(int i=k; i<=n; i++){
            res[i] = prod;
            prod = (prod * modInverse(res[i-k])) % 1000000007;
            prod = (prod * res[i]) % 1000000007;
        }
        return (int)res[n];
    }
    
    public long modInverse(long num){
        return power(num, 1000000005);
    }
    
    public long power(long base, long exp){
        long res = 1;
        base %= 1000000007;
        while(exp > 0){
            if(exp % 2 == 1){
                res = (res * base) % 1000000007; 
            }
            base = (base * base) % 1000000007;
            exp /= 2;
        }
        return res;
    }
}