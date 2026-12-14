class Solution {
    public String reverseWords(String s) {
     s = s.trim();
     String[] str = s.split("\\s+");
     String h = "";
     for(int i=str.length-1;i>=0;i--){
        h+=str[i]+" ";
     }
     h = h.trim();
     return h;
    }
}