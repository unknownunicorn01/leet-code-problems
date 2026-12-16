class Solution {
    public int addDigits(int num) {
        if(num == 0) return 0;
        if(num <= 9 && num >= -9) return num;
        if(num % 9 == 0) return 9;
        int n = 10;
        int sign = 1;
        if(num < 0){
            num = num*(-1);
            sign = -1;
        }
        while(n > 9){
            n = 0;
            while(num > 0){
                n += num%10;
                num /= 10;
            }
            if(n > 9){
                num = n;
            }
        } 
        return sign*n;
    }
}