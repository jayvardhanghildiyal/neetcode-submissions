// negative marking
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        // change all negative numbers to zero
        // because they don't really contribute towards finding our answer
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                nums[i] = 0;
            }
        }

        // then, we start negative marking
        // if value x exists, mark nums[x - 1] as negative
        for (int i = 0; i < n; i++) {
            int value = Math.abs(nums[i]);

            // non-zero value ? make it negative
            if (value > 0 && value <= n) {
                if (nums[value - 1] == 0) {
                    nums[value - 1] = -1 * (n + 1);
                } else if (nums[value - 1] > 0) {
                    nums[value - 1] *= -1;
                }
            }
        }

        // the first number encountered to be non-negative or zero 
        // is probably our answer
        for (int i = 0; i < n; i++) {
            if (nums[i] >= 0) {
                return i + 1;
            }
        }

        return n + 1;
    }
}

// [-1, -2, -4, -5, -6, 3, 1]