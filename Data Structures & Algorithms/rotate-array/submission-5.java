// reverse subarrays
// since we are rotating to the right
// the last k numbers belong in the front
// reverse array and then reverse the two subarrays in front and in back
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public void reverse (int [] nums, int l, int r) {
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l += 1;
            r -= 1;
        }
    }
}

// [1, 2, 3, 4, 5, 6, 7], k = 3
// reverse -> [7, 6, 5, 4, 3, 2, 1]
// [7, 6, 5 || 4, 3, 2, 1]
// [5, 6, 7, 1, 2, 3, 4]