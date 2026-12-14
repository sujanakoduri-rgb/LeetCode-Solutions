class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        String[] str = s.split("\\s+");
        String op = str[str.length-1];
        return op.length();
    }
}