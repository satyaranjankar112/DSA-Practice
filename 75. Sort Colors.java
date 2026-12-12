class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0; 
        int high = nums.length - 1;
        int temp1 = 0;
        int temp2 = 0;
        while (mid <= high){
            if (nums[mid] == 0){
                // Swap(nums, low, mid);
                temp1 = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp1;
                mid++;
                low++;
            }
            else if (nums[mid] == 1){
                mid++;
            }
            else {
                // Swap(nums, mid, high);
                temp2 = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp2;
                high--;
            }
        }
    }
}
