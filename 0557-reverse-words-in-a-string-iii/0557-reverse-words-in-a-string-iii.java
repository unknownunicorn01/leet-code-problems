class Solution {
    public String reverseIt(String s){
        char[] ch = s.toCharArray();
        int i=0;
        int j=s.length() -1;
        while(i < j){
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
        return new String(ch);
    }
    public String reverseWords(String s) {
        int i=0;
        int j=0;
        String str = "";
        while(j <= s.length()){
            if(j == s.length() || s.charAt(j) ==' '){
                str += reverseIt(s.substring(i,j));
                i = j+1;
                if(j != s.length()) str += ' ';
            }
            j++;
        }
        return str;
    }
}