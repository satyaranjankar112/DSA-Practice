class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int res = -1;
        for (int i = 0; i < bloomDay.length; i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }
        while (low <= high){
            int mid = low + (high - low) / 2;
            boolean ans = canMake(bloomDay, mid, m, k);
            if (ans){
                res = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return res;
    }
    public boolean canMake(int[] bloomDay, int day, int m, int k){
        int consecutive = 0;
        int bouquets = 0;
        for (int i = 0; i < bloomDay.length; i++){
            if (bloomDay[i] <= day){
                consecutive++;
                if (consecutive == k){
                    bouquets++;
                    consecutive = 0;
                }
            }
            else{
                consecutive = 0;
            }
        }
        return bouquets >= m;
    }
}