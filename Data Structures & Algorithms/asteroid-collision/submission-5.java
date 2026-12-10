class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        // index for 
        int j = -1;

        for (int a : asteroids) {
            // same thing
            // orientation condition for asteroid collision
            while (j >= 0 && asteroids[j] > 0 && a < 0) {
                if (asteroids[j] > Math.abs(a)) {
                    a = 0;
                    break;
                } else if (asteroids[j] == Math.abs(a)) {
                    j -= 1;
                    a = 0;
                    break;
                } else {
                    // if the new incoming asteroids is bigger
                    // continue !
                    j -= 1;
                }

                // [2, 4, -4, -1]
                // [2j, 4, 0, 0]
            }

            // collision condition not met
            // or new asteroid destroys existing ones
            // add new number !
            if (a != 0) {
                j += 1;
                asteroids[j] = a;
            }
        }

        // return subarray of what we have
        return Arrays.copyOfRange(asteroids, 0, j + 1);
    }
}