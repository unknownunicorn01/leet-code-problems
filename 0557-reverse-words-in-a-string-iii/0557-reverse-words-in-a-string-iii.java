class Solution {
    public String reverseIt(String s){
        char[] ch = new char[s.length()];
        int i=0;
        int j=s.length() -1;
        while(i < j){
            ch[j] = s.charAt(i);
            ch[i] = s.charAt(j);
            i++;
            j--;
        }
        if(i == j && s.length()%2 == 1) ch[i] = s.charAt(i);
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