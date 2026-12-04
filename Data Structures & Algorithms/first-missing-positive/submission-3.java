// cycle sort
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i = 0;

        // swap number in [1, n + 1] to their place
        // we only need to swap this range of numbers
        // any other number that is missing in the sorted sequence is the answer anyways
        while (i < n) {
            // if we encounter a zero or a negative number
            // and if we get a number way out of the [1, n + 1] range
            // we move on
            if (nums[i] <= 0 || nums[i] > n) {
                i += 1;
                continue ;
            }

            int value = nums[i];

            // not equal to case probably account for duplicate values as well
            // if a number is not at the position it's supposed to be at for [1, n + 1]
            if (nums[i] != nums[value - 1]) {
                // in case we make a sort
                // we might wanna sort the number we swapped
                // thus, don't increment !
                int temp = nums[i];
                nums[i] = nums[value - 1];
                nums[value - 1] = temp;
            } else {
                // if the number is at it's position
                // and all is good
                i += 1;
            }
        }   

        // [1, 2, 3, 4, 5, 6, 1]

        // do same thing
        // check for the first number that is missing
        for (int j = 0; j < n; j++) {
            if (nums[j] != j + 1) {
                return j + 1;
            }
        }

        // nothing was missing
        // return max value
        return n + 1;   
    }
}