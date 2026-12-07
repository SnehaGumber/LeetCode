class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;

        int l = 0;
        int h = n-1;

        while(l < h){
            int mid = l + (h-l) / 2;
            if(mid%2 != 0) mid = mid - 1;
            if(nums[mid] == nums[mid+1]) l = mid + 2;
            else h = mid;
        }

        return nums[l];
    }
}