class Solution {
    public int countOdds(int low, int high) {
       if(high < low) return -1;
       if(high%2 == 0 && low %2 == 0) return (high-low)/2;
       return ((high-low)/2)+1;
    }
}