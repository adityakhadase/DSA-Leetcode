class Solution {
    public int numOfSubarrays(int[] arr, int k, int th) {
        int left = 0;
        int sum = 0;
        int count = 0;
        for (left = 0; left < k; left++) {
            sum += arr[left];
        }
        if (sum >= k * th) {
            count++;
        }
        left=0;
        for (int i = k; i < arr.length; i++) {
            sum = sum + arr[i] - arr[left];
            if (sum >= k * th) {
                count++;
            }
            left++;
        }

        return count;

    }
}