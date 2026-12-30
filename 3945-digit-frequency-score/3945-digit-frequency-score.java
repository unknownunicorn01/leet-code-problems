class Solution {
    public int digitFrequencyScore(int n) {
        int score[] = new int[10];
        int temp = n;
        while(temp != 0){
            int d = temp%10;
            score[d]++;
            temp /= 10;
        }
        int result = 0;
        for(int i=0;i<10;i++){
            result += i*score[i];
        }
        return result;
    }
}