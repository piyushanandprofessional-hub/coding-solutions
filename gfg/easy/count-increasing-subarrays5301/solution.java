class Solution {
    public int countIncreasing(int[] arr) {
        // code here
        int ans=0;
        int count=1;
        
        for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[i-1]){
                count++;
                ans += count -1;
            }
            else{
                count =1;
            }
        }
        return ans;
    }
}
