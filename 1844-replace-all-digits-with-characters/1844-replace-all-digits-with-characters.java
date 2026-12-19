class Solution {
    public String replaceDigits(String s) {
        if(s.charAt(0) < 'a' && s.charAt(0) > 'z' || s.length() == 1) return s;
        char[] arr = s.toCharArray();
        for(int i=1;i<s.length();i++){
            if(arr[i] > 'z' || arr[i] < 'a'){
                char ch = arr[i-1];
                arr[i] = (char)(ch + (arr[i] - '0'));
            }
        } 
        return new String(arr);
    }
}