class Solution {
    public int maxOperations(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int op=0;
        for(int num : map.keySet()){
            if(map.keySet().contains(k-num) && num!=k-num){
                op+=Math.min(map.get(num),map.get(k-num));
                map.put(num,0);
                map.put(k-num,0);
                }
                else if(num==k-num && map.get(num)>=2){
                    op+=map.get(num)/2;
                    map.put(num,map.get(num)%2);
                }
            }
        
        return op;
    }
}