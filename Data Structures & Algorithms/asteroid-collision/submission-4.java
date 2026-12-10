// cleaner stack version
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int a : asteroids) {
            // this is the only collision condition !
            // we have a positive asteroid at the top of the stack
            // and a negative asteroid approaching it
            while (!stack.isEmpty() && a < 0 && stack.peek() > 0) {
                // instead of using a magnitude check, we can also take their difference !
                // now that we have ensured that the asteroid will collide
                int diff = a + stack.peek();

                if (diff < 0) {
                    // new asteroid is bigger
                    stack.pop();
                } else if (diff > 0) {
                    // stack.peek() was bigger
                    // no need to add 
                    a = 0;
                } else {
                    // if the diff is zero
                    // both will be pulled out !
                    a = 0;
                    stack.pop();
                }
            }
            
            // after the new asteroid removes all the ones it can
            // add it !
            if (a != 0) {
                stack.add(a);
            }
        }

        return stack.stream().mapToInt(i -> i).toArray();
    }
}