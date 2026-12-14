class Solution {
    public String replaceDigits(String s) {
        String str = "";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i%2!=0){
                ch = (char)(s.charAt(i-1)+(ch-'0'));
            }
            str+=ch;
        }
        return str;
    }
}