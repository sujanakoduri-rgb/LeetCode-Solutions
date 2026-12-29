
class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shifts = 0;

        // Find the common prefix
        while (left != right) {
            left >>= 1;
            right >>= 1;
            shifts++;
        }

        // Restore the common prefix position
        return left << shifts;
    }
}
