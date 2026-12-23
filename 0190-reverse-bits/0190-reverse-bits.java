class Solution {
    public int reverseBits(int n) {
        
        String bits =Integer.toBinaryString(n);
        bits="0".repeat(32-bits.length())+bits;
        String rev = new StringBuilder(bits).reverse().toString();
        int ans = Integer.parseUnsignedInt(rev, 2);
        return ans;
    }
}