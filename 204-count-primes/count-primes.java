class Solution {
    public int countPrimes(int n) {
        boolean[] prime = new boolean[n];
        int c = 0;

        for(int i = 2; i < n; i++){
            if(!prime[i]){
                c++;
                for(int j = 2*i; j < n; j = j+i){
                    prime[j] = true;
                }
            }
        }
        return c;
    }
}