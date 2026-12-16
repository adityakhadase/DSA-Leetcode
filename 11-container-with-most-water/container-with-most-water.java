class Solution {
    public int maxArea(int[] height) {
        int maxWater=0;
        int left=0;
        int right=height.length-1;
        while(left < right){
            int min=Math.min(height[left],height[right]);
            int water=min*(right-left);
            if(maxWater<water){
                maxWater=water;
            }
            if(height[left]>height[right]){
                right--;
            }else{
                left++;
            }
        }
        return maxWater;
    }
}