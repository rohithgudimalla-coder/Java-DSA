class Solution {
    public boolean hasAlternatingBits(int n) {
        if(n==0){
            return true;
        }
        while(n>0){
            int prev=n&1;
            n=n>>>1;
            if(prev==(n&1)){
                return false;
            }
        }
        return true;
    }
}