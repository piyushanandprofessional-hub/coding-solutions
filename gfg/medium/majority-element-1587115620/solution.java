class Solution {
    int majorityElement(int arr[]) {
        // code here
        int cand =0;
        int count =0;
        
        for(int i=0;i<arr.length;i++){
            if(count == 0){
                cand = arr[i];
            }
            if(arr[i] == cand){
                count++;
            }else{
                count--;
            }
        }
        count =0;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i] == cand){
                count++;
            }
        }
        if(count>arr.length/2){
            return cand;
        }
        return -1;
    }
}