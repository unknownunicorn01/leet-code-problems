class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        if(arr.length < 3) return false;
        int n = 0;
        for(int i=0;i<arr.length;i++){
            n = 0;
            while(i < arr.length && arr[i] % 2 == 1){
                n++;
                i++;
                if(n == 3) return true;
            }
        }
        return false;
    }
}