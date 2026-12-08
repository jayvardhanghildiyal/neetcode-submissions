class Solution {
    public int numRescueBoats(int[] people, int limit) {
        // if a person's weight is equal to the boat, that's just an increment right there

        // information to utilize
        // need to pair big number with small number for efficiency
        // people[i] is always <= limit

        // solution number 1 : sorting and two pointers
        // limit = 6, [5, 1, 4, 2] -> [1, 2, 4, 5]
        // limit = 3, [1, 3, 2, 3, 2] -> [1, 2, 2]

        Arrays.sort(people);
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
        // solution number 2 : hashset
        // [5, 1, 4, 1], limit = 8
        // probably doesn't work
    }
}
