    class Solution {
        public ArrayList<Integer> findMajority(int[] arr) {
            // code here
            int count1 =0, count2=0;
            int candidate1=0, candidate2=0;
            
            for (int num : arr) {
    
                        if (num == candidate1 && count1 > 0) {
                            count1++;
                        }
                        else if (num == candidate2 && count2 > 0) {
                            count2++;
                        }
                        else if (count1 == 0) {
                            candidate1 = num;
                            count1 = 1;
                        }
                        else if (count2 == 0) {
                            candidate2 = num;
                            count2 = 1;
                        }
                        else {
                            count1--;
                            count2--;
                        }
                    }
                    count1 = 0;
                     count2 = 0;
    
                           for (int num : arr) {
                               if (num == candidate1) {
                                   count1++;
                               }
                               else if (num == candidate2) {
                                   count2++;
                               }
                           }
    
                           // Step 3: Store valid majority elements
                           ArrayList<Integer> result = new ArrayList<>();
    
                           if (count1 > arr.length / 3) {
                               result.add(candidate1);
                           }
    
                           if (count2 > arr.length / 3) {
                               result.add(candidate2);
                           }
    
                           // Step 4: Sort in increasing order
                           Collections.sort(result);
    
                           return result;
        }
    }