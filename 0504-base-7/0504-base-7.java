class Solution {
    public String convertToBase7(int num) {
        // if(num == 0) return "0";
        // int sign = 1;
        // if(num < 0){
        //     num *= -1;
        //     sign = -1;
        // }
        // String[] seven = {"0","1","2","3","4","5","6"};
        // String base = "";
        // while(num > 0){
        //     int n = num%7;
        //     base = seven[n] + base;
        //     num /= 7;
        // }
        // if(sign == -1) return "-"+base;
        // return base;

        /*
                OR SIMPLY YOU CAN PULL THIS MVOE GIVEN BELLOW
        */

        return Integer.toString(num,7);
    }
}