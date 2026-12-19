class Solution {
    int lowerBound(int[] arr, int target) {
        // code here
        int low=0;
        int high=arr.length;
        
        while(low<high){
            int mid = low +(high-low)/2;
            
            if(arr[mid]>=target){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}
