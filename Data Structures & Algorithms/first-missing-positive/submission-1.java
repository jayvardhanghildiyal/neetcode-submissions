// hashmap
class Solution {
    public int firstMissingPositive(int[] nums) {
        // keep track of largest number in array
        // we get to know upper range through this
        int max = Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();

        // add elements to the set
        for (int num : nums) {
            max = Math.max(max, num);
            set.add(num);
        }

        // find the answer
        for (int i = 1; i < max; i++) {
            if (set.contains(i)) {
                continue;
            }

            return i;
        }

        // returning 1 for the case where every number in the array is negative
        return Math.max(max + 1, 1);
    }
}