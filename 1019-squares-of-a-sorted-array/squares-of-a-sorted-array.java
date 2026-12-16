class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int i=nums.length-1;
        int[] ans = new int[nums.length];
        while(left<=right){
            if(nums[left] * nums[left] > nums[right] * nums[right]){
                ans[i]=nums[left]*nums[left];
                left++;
                i--;
            }else{
                ans[i]=nums[right]*nums[right];
                right--;
                i--;
            }
        }
        return ans;
    }
}