class Solution {
    public String reverseVowels(String s) {
        String str = "aeiouAEIOU";
        char[] arr = s.toCharArray();
        int i=0;
        int j = s.length()-1;
        while(i < j){
            char a = arr[i];
            char b = arr[j];
            while(!(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U')){
                if(i != arr.length-1) a = arr[++i];
                else break;
            }

            while(!(b=='a'||b=='e'||b=='i'||b=='o'||b=='u'||b=='A'||b=='E'||b=='I'||b=='O'||b=='U')){
                if(j != 0) b = arr[--j];
                else break;
            }

            if( i < j ){
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            i++;
            j--;
        }
        return new String(arr);
    }
}