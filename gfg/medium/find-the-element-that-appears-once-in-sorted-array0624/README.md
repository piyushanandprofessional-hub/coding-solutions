# Single Among Doubles in a Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a sorted array **arr[]**. Find the element that appears only **once** in the array. All other elements appear exactly **twice**. 

 **Examples:** 

```
Input: arr[] = [1, 1, 2, 2, 3, 3, 4, 50, 50, 65, 65]
Output: 4
Explanation: 4 is the only element that appears exactly once.

``` ```
Input: arr[] = [5]
Output: 5
Explanation: 5 is the only element that appears exactly once.
``` ```
Input: arr[] = [1, 2, 2, 3, 3]
Output: 1
Explanation: 1 is the only element that appears exactly once.
```

## Solution

**Language:** Java  
**Runtime:** 0.36 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:36:11.048Z  

```java
class Solution {
    int single(int[] arr) {
        // code here
        int low=0;
        int high=arr.length-1;
        
        while(low<high){
            int mid=low+(high-low)/2;
            
            if(mid%2 == 1){
                mid--;
            }
            if(arr[mid]==arr[mid+1]){
                low = mid +2;
            }
            else{
                high = mid;
            }
        }
        return arr[low];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-element-that-appears-once-in-sorted-array0624/1)