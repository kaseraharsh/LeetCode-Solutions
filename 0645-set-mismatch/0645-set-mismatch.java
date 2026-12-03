class Solution {
    public int[] findErrorNums(int[] nums) {
        int [] ans = new int[2];
        int i=0;
        while(i<nums.length){
            int idx = nums[i]-1;
            if(nums[i]==i+1 || nums[i]== nums[idx] ) i++;
            else{
                int temp=nums[i];
                nums[i]= nums[idx];
                nums[idx]= temp;
            }
        }
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                ans[0]= nums[i];
                ans[1]= i+1;
                break;
            }
        }
        return ans;
    }
}