class Solution {
    public Boolean isThere(String s){
        int len = s.length();
        int i = 0;
        String str = "qwertyuiopQWERTYUIOP";
        while(i != len && str.contains(s.substring(i,i+1))){
            i++;
        }
        if(i == s.length()) return true;
        if(i != 0) return false;
        str = "asdfghjklASDFGHJKL";
        while(i != len && str.contains(s.substring(i,i+1))){
            i++;
        }
        if(i == s.length()) return true;
        if(i != 0) return false;
        str = "zxcvbnmZXCVBNM";
        while(i != len && str.contains(s.substring(i,i+1))){
            i++;
        }
        if(i == s.length()) return true;
        return false;
    }
    public String[] findWords(String[] words) {
        int i = 0;
        Stack<String> st = new Stack<>();
        for(String s : words){
            if(isThere(s)){
                i++;
                st.push(s);
            }
        }
        String[] result = new String[i];
        for(int j = i-1;j >= 0; j--){
            result[j] = st.pop();
        }
        return result;
    }
}