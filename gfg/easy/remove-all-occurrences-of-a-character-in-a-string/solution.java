class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        // code here
        StringBuilder sc = new StringBuilder();
        
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != c){
                sc.append(s.charAt(i));
            }
        }
        s.setLength(0);
        s.append(sc);
    }
}