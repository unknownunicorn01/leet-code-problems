class Solution {
    public boolean isPerfectSquare(int num) {
        if(num < 0) return false;
        if(num == 1 || num == 4) return true;
        for(int i=0;i<num/2;i++){
            int n = i*i;
            if(n == num) return true;
            if(n > num) return false;
        }
        return false;
    }
}