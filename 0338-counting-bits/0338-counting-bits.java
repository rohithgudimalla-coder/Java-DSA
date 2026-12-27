class Solution {
    public int[] countBits(int n) {
        int a[]=new int[n+1];
        a[0]=0;
        for(int i=1;i<=n;i++){
            int m=i;
            int count=0;
            while(m>0){
                if((m&1)==1){
                    count++;
                }
                m=m>>>1;
            }
            a[i]=count;
        }
        return a;
    }
}