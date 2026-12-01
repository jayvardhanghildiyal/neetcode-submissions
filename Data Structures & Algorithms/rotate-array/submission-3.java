// extra space
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int[] answer = new int[n];

        // account for k being greater than the array length
        // modding by n accounts for one complete rotation
        // which is basically the same as doing nothing right ?
        k %= n;

        // add the numbers in the new rotated order
        for (int i = 0; i < n; i++) {
            answer[i] = nums[(n - k + i) % n];
        }

        // replace the numbers in num with the new order
        for (int i = 0; i < n; i++) {
            nums[i] = answer[i];
        }
    }   
}

// [1, 2, 3, 4, 5, 6, 7], k = 3
// [5, 6, 7, 1, 2, 3, 4]