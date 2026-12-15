class Solution {
    public int towerOfHanoi(int n, int from, int to, int aux) {
        // code here
        if(n==0){
            return 0;
        }
        int first = towerOfHanoi(n-1,from,aux,to);
        int second =1;
        int third =towerOfHanoi(n-1,aux,to,from);
        return first+second+third;
    }
}
