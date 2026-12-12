class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long max1=Math.abs((long)nums[0])*Math.abs((long)nums[nums.length-1]);
        long max2=Math.abs((long)nums[0])*Math.abs((long)nums[1]);
        long max3=Math.abs((long)nums[nums.length-1])*Math.abs((long)nums[nums.length-2]);
        long maxf=Math.max(max1,max2);
        maxf=Math.max(maxf,max3);
        long mul=100000;
        return maxf*mul;
    }
}