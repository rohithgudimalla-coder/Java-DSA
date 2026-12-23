class Solution {
    public int reverse(int x) {
        int sign=0;
        if(x<0){
            x=-x;
            sign=1;
        }
        int temp=x;
        int rev=0;

        while(temp>0){
            int rem=temp%10;
            if(rev>Integer.MAX_VALUE/10 || (rev==(Integer.MAX_VALUE/10) &&rem>(sign==1?8:7)) ){
                return 0;
            }
            rev=rev*10+rem;
            
            temp/=10;
        }
        if(sign==1){
            rev=-rev;
            return rev;
        }
        return rev;
    }
}