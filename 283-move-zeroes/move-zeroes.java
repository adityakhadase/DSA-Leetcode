class Solution {
    public void moveZeroes(int[] nums) {
        int f=0;
        int s=1;
        while(s<nums.length){
            if(nums[f]!=0){
                f++;
                s++;
            }
            else if(nums[f]==0&&nums[s]!=0){
                swap(nums,f,s);
                f++;
                s++;
            }
            else if(nums[f]==0&&nums[s]==0){
                s++;
            }
        }


        
    }
    public void swap(int[]nums,int i,int j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
        }
}