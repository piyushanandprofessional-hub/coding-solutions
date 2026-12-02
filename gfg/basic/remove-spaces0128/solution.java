class Solution {
    public String removeSpaces(String s) {
        // code here
        StringBuilder sc = new StringBuilder ();
        
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != ' '){
                sc.append(s.charAt(i));
            }
        }
        return sc.toString();
    }
}