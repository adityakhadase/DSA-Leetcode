class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int [] rs=new int[n];
        rs[0]=1;
        for(int i=1;i<n;i++){
            rs[i]=nums[i-1]*rs[i-1];
        }
        int right=1;
        for(int j=n-1;j>=0;j--){
            rs[j]*=right;
            right*=nums[j];
        }



        return rs;
    }
}