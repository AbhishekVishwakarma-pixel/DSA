class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> hm=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        int more=target-nums[i];
        if(hm.containsKey(more)) return new int[]{hm.get(more),i};
        hm.put(nums[i],i);
       }
       return new int[] {};

    }
}