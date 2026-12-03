class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
         List<Integer> ans= new ArrayList<>();
         int i=0;
         while(i<nums.length){
            int idx=nums[i]-1;
            if(nums[i]==i+1 || nums[idx]== nums[i]) i++;
            else{
                int temp=nums[i];
                nums[i]=nums[idx];
                nums[idx]=temp;
            }
         }
       for(i=0;i<nums.length;i++) {
        if(nums[i]!=i+1) ans.add(i+1);
       }
         return ans;
    }
}