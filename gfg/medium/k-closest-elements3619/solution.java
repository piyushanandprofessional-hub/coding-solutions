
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
