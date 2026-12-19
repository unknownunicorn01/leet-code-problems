class Solution {
    public String reverseWords(String s) {
        if(s.length() == 0) return "";
        char[] ch = s.toCharArray();
        int start = 0;
        for(int i=0;i<s.length();i++){
            if(i == s.length()-1 || ch[i+1] == ' '){
                int end = i;
                while(start < end){
                    char temp = ch[start];
                    ch[start] = ch[end];
                    ch[end] = temp;
                    start++;
                    end--;
                }
                start = i+2;
            }
        }
        return new String(ch);
    }
}