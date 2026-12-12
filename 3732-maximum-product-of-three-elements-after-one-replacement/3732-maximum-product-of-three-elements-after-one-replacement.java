class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;
        long max = Math.abs(nums[0]);
        long secMax = Integer.MIN_VALUE;
        long prod = 1;

        for(int i = 1; i < n; i++){

            int num = Math.abs(nums[i]);
            if(num >= max){
                secMax = max;
                max = num;
            }
            else if (num < max && num > secMax){
                secMax = num;
            }
        }
        prod=max*secMax*100000L;
        return prod;

    }
}