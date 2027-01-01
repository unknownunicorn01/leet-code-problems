class Solution {
    public int arraySign(int[] nums) {
        int n = nums.length;
        int product = 0;

        for(int i=0;i<n;i++)
        {
            if(nums[i] == 0)
            {
                return 0;
            }
            else if(nums[i] < 0)
            {
                product++;
            }
        }

        if(product % 2 == 0)
        {
            return 1;
        }
        else
        {
            return -1;
        }
    }
}