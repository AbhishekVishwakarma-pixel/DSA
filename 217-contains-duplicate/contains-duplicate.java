class Solution {
    public boolean containsDuplicate(int[] nums) {
       int n= nums.length;
       int[] arr=nums;
       Arrays.sort(arr);
       int i=0;
       int j=1;
       while(j<n){
        if(arr[i]==arr[j]) return true;
        i++;
        j++;
       }
       return false;
    }
}