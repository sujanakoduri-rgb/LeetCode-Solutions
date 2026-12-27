class Solution {
    public String trafficSignal(int t) {
        String s = "";
        if(t==0) s = "Green";
        if(t==30) s = "Orange";
        if(t>30 && t<=90) s = "Red";
        else s = "Invalid";
        return s;
    }
}