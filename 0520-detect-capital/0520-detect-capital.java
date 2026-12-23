class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.length() < 2) return true;
        if(word.charAt(0) >= 'a' && word.charAt(0) <= 'z'){
            for(char ch : word.toCharArray()){
                if(ch < 'a' || ch > 'z') return false;
            }
        }
        else{
            if((word.charAt(0) >= 'A' && word.charAt(0) <= 'Z') && (word.charAt(1) <= 'Z' && word.charAt(1) >= 'A')){
                for(char ch : word.toCharArray()){
                    if(ch < 'A' || ch > 'Z') return false;
                }
            }
            else{
                for(int i=1;i<word.length();i++){
                    if(word.charAt(i) < 'a' || word.charAt(i) > 'z') return false;
                }
            }
        }
        return true;
    }
}