// brute force
// rotate the array one element at a time
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        while (k > 0) {
            int temp = nums[n - 1];
            // don't replace the first element
            for (int i = n - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }

            nums[0] = temp;
            k -= 1;
        }
    }
}


// [1, 2, 3, 4, 5, 6, 7], k = 3
// [7, 1, 2, 3, 4, 5, 6], k = 3
// (index + shift) % n
// first n - k numbers and last k numbers