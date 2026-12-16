class Solution {
    public int trap(int[] h) {
        int lmax = 0;
        int rmax = 0;
        int[] larr = new int[h.length];
        int[] rarr = new int[h.length];

        for (int i = 0; i < h.length; i++) {
            lmax = Math.max(lmax, h[i]);
            larr[i] = lmax;
        }
        for (int j = h.length - 1; j >= 0; j--) {
            rmax = Math.max(rmax, h[j]);
            rarr[j] = rmax;
        }
        int water = 0;
        for (int k = 0; k < h.length; k++) {
            water += Math.min(larr[k], rarr[k]) - h[k];
        }

        return water;
    }
}
