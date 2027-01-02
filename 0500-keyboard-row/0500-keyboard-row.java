class Solution {
    public Boolean isThere(String word){
        String s = word.toLowerCase();
        int len = s.length();
        int i = 0;
        String str = "qwertyuiop";
        while(i != len && str.contains(s.substring(i,i+1))){
            i++;
        }
        if(i == s.length()) return true;
        if(i != 0) return false;
        str = "asdfghjkl";
        while(i != len && str.contains(s.substring(i,i+1))){
            i++;
        }
        if(i == s.length()) return true;
        if(i != 0) return false;
        str = "zxcvbnm";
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