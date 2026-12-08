// counting sort
// only done when certain conditions are met
// 1. non-negative integers in the array
// 2. range of values / numbers is relatively / significantly smaller than the length of the array

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        
        // counting sort works by counting frequencies of values in array
        // and recording them using indices of another array
        // so we can use limit + 1 for length
        // but the max number in the array might be much smaller, i guess ?
        // so we can use O(n) to traverse once and find it
        int max = Integer.MIN_VALUE;

        for (int peep : people) {
            max = Math.max(max, peep);
        }
        
        // frequency recording array
        int[] freq = new int[max + 1];

        // record the frequencies
        for (int num : people) {
            freq[num] += 1;
        }

        int index = 0;
        // update original array
        for (int i = 0; i < freq.length; i++) {
            while (freq[i] > 0) {
                people[index] = i;
                freq[i] -= 1;
                index += 1;
            }
        }

        // same logic as before
        int l = 0, r = people.length - 1, count = 0;

        while (l <= r) {
            int lnum = people[l];
            int rnum = people[r];

            if (rnum == limit || lnum + rnum > limit) {
                r -= 1;
            } else {
                l += 1;
                r -= 1;
            }

            count += 1;
        }

        return count;
    }
}

// [1, 2, 4, 5]
// [0, 0, 0, 0, 0, 1i]