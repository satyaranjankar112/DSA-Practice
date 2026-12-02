class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max = -1;
        for (int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);
        }
        int low = 1;
        int high = max;
        int ans = -1;
        while (low <= high){
            int mid = low + (high - low) / 2;
            if (valid(nums, mid) <= threshold){
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return ans;
    }
    public long valid(int[] nums, int mid){
        long sum = 0;
        for (int i = 0; i < nums.length; i++){
            sum += (nums[i] + mid - 1) / mid;
        }
        return sum;
    }
}