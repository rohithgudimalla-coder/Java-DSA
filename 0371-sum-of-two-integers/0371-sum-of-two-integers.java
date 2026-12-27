class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // Positions where both bits are 1, shifted left
            a = a ^ b;                // Sum of bits ignoring carry
            b = carry;                // Next round adds the carry
        }
        return a;
    }
}