class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length==1){
            return 0;
        }
        long first=nums[0];
        long sec=0;
        for(int i=1;i<nums.length;i++){
            sec+=nums[i];
        }
        long diff=Long.MAX_VALUE;
        long temp=Math.abs(first-sec/(nums.length-1));
        if(temp<diff){
            diff=temp;
        }
        int index=0;
       for(int i=1;i<nums.length;i++){
        first=first+nums[i];
        sec=sec-nums[i];
        if(i==nums.length-1){
            temp=Math.abs(first/(i+1)-sec);
        }
        else{
        temp=Math.abs(first/(i+1)-sec/(nums.length-1-i));
       }
        if(temp<diff){
            diff=temp;
            index=i;
        }
       }
        return index;
    }
}