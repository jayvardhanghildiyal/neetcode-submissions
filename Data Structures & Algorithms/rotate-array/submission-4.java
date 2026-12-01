// cyclic traversal
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        int count = 0;

        // count keeps track of the number of swaps 
        for (int start = 0; count < n; start++) {
            // fetch index and position of a number
            int currentIndex = start;
            int currentNum = nums[start];

            do {
                // fetch the index and position of it's intended position
                int nextIndex = (currentIndex + k) % n;
                int nextNum = nums[nextIndex];

                // switcheroo
                nums[nextIndex] = currentNum;
                currentNum = nextNum; // hold the value of the number that was replaced
                currentIndex = nextIndex; // continue traversal from the replaced index value
                count += 1;
            } while (start != currentIndex) ;
        }
    }
}

// [1, 2, 3, 4, 5, 6, 7], k = 3
// [5, 6, 7, 1, 2, 3, 4], i = 0, num = 1, count = 7
// (index + shift) % n
// first n - k numbers and last k numbers