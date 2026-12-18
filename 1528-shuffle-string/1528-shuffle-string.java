class Solution {
    public String restoreString(String s, int[] indices) {
        if(s.length() != indices.length) return "";
        char[] ch = new char[indices.length];
        for(int i=0;i<indices.length;i++){
            ch[indices[i]] = s.charAt(i);
        }
        return new String(ch);
    }
}