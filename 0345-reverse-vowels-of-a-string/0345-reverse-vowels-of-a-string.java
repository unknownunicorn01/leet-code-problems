class Solution {
    public String reverseVowels(String s) {
        String str = "aeiouAEIOU";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(str.contains(s.substring(i,i+1))) st.push(s.charAt(i));
        }
        String newStr = "";
        for(int i=0;i<s.length();i++){
            if(str.contains(s.substring(i,i+1))){
                newStr += st.pop().toString();
            }
            else{
                newStr += s.substring(i,i+1);
            }
        }

        return newStr;
    }
}