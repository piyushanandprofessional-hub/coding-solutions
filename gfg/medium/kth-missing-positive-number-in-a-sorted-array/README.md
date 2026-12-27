# Kth Missing Positive in Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a sorted array of distinct positive integers arr[] and a number **k**, You need to find the kth positive number that is missing from the arr[].

 **Examples:** 

```
Input: arr[] = [2, 3, 4, 7, 11], k = 5
Output: 9
Explanation: Missing are 1, 5, 6, 8, 9, 10… and 5th missing number is 9.

``` ```
Input: arr[] = [1, 2, 3], k = 2
Output: 5
Explanation: Missing are 4, 5, 6… and 2nd missing number is 5.

``` ```
Input: arr[] = [3, 5, 9, 10, 11, 12], k = 2
Output: 2
Explanation: Missing are 1, 2, 4, 6… and 2nd missing number is 2.
```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T16:06:19.040Z  

```java
class Solution {
    public int kthMissing(int[] arr, int k) {
        // code here
        int left=0;
        int right=arr.length-1;
        
        while(left <= right){
            int mid = left +(right-left)/2;
            
            int missing = arr[mid] - (mid + 1);
            
            if(missing < k){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return left+k;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kth-missing-positive-number-in-a-sorted-array/1)