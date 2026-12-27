class Solution {
    public int numberOfSteps(int num) {
        if(num == 0) return num;
        int steps = 0;
        while(num != 0){
            steps++;
            if(num%2 == 0) num /= 2;
            else num--;
        }
        return steps;
    }
}