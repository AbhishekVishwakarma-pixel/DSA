class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int k=nums[i];
            for(int j=i+1;j<n;j++){
                if(k==nums[j]) return true;
            }
        }
        return false;
    }
}