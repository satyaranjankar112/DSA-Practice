class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = -1;
        for (int i = 0; i < piles.length; i++){
            max = Math.max(max, piles[i]);
        }
        int low = 1;
        int high = max;
        int ans = -1;
        while (low <= high){
            int mid = low + (high - low) / 2;
            if (valid(mid, piles) <= (long)h){
                ans = mid;
                high = mid - 1;
            }
            else
                low = mid + 1;
        }
        return ans;
    }
    public long valid(int mid, int[] piles){
        long total = 0;
        for (int i = 0; i < piles.length; i++){
            total += (piles[i] + mid - 1) / mid;
        }
        return total;
    }
}
