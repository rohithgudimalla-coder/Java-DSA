import java.math.BigInteger;
class Solution {
    public String addBinary(String a, String b) {
        BigInteger m=new BigInteger(a,2);
        BigInteger n=new BigInteger(b,2);
        
        return m.add(n).toString(2);
    }
}