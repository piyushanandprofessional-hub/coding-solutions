class Solution {
    public static boolean checkPangram(String s) {
        // code here
        boolean[] arr = new boolean[26];
        
        for(int i=0;i<s.length();i++){
            char ch = Character.toLowerCase(s.charAt(i));
            
            if(ch>= 'a' && ch<= 'z'){
                arr[ch - 'a'] = true;
            }
        }
        for(int i=0;i<26;i++){
            if(!arr[i]){
                return false;
            }
        }
        return true;
    }
}