# K Closest in Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a sorted array **arr[]** of unique integers, an integer **k**, and a target value **x**. Return exactly k elements from the array closest to x, excluding x if it exists.

An element a is closer to x than b if:

- |a - x| < |b - x|, or
- |a - x| == |b - x| and a > b (i.e., prefer the larger element if tied)

Return the k closest elements in order of closeness.

 **Examples:** 

```
Input: arr[] = [1, 3, 4, 10, 12], k = 2, x = 4
Output: [3, 1]
Explanation: 4 is excluded from the consideration.
The closest element to 4 is 3 with a distance of 1.
The next closest element is 1 with a distance of 3.
``` ```
Input: arr[] = [10, 20, 30, 40, 50], k = 3, x = 25
Output: [30, 20, 40]
Explanation: First closest element to 25 is 30, since 30 > 20.
Second closest element to 25 is 20.
Third closest element to 25 is 40.
```

## Solution

**Language:** Java  
**Runtime:** 1.3 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:55:59.275Z  

```java

class Solution {
    public ArrayList<Integer> findKClosest(int[] arr, int k, int x) {

        ArrayList<Integer> ans = new ArrayList<>();

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        int i = right;
        int j = left;

    
        if (i >= 0 && arr[i] == x) {
            i--;
        }

        while (ans.size() < k) {

            if (i < 0) {
                ans.add(arr[j++]);
            }
            else if (j >= arr.length) {
                ans.add(arr[i--]);
            }
            else if (Math.abs(arr[i] - x) < Math.abs(arr[j] - x)) {
                ans.add(arr[i--]);
            }
            else {
                ans.add(arr[j++]);
            }
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/k-closest-elements3619/1)