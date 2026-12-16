class Solution {
    public boolean checkString(String s) {
        // if(s.length() == 0) return true;
        // for(int i=1;i<s.length();i++){
        //     char b = s.charAt(i);
        //     char a = s.charAt(i-1);
        //     if(b == 'a' && a == 'b') return false;
        // }
        // return true;
        return !s.contains("ba");
    }
}