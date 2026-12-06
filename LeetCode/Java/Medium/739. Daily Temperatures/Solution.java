class Solution {
    public int[] dailyTemperatures(int[] t) {
        int temp = 0;
        int n = t.length;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
            if(t[j]>t[i]){
            arr[i]=j-i;
            break;
            }
        }
        }
        return arr;
    }
}