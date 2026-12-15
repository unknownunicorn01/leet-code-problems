class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length() == 0) return -1;
        int i = 0;
        int j = s.length() -1;
        while(i <= j){
            if(s.charAt(i) == s.charAt(j)) return i;
            i++;
            j--;
        }
        return -1;
    }
}