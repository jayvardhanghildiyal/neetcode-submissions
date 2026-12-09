class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();


        // [-2, -1, 1, 2]
        // [-2, -1, ]
        for (int i = 0; i < asteroids.length; ) {
            int curr = asteroids[i];

            if (stack.isEmpty()) {
                stack.push(curr);
                i += 1;
            } else if (stack.peek() < 0 && curr < 0 || stack.peek() > 0 && curr > 0) {
                // both asteroids have the same sign
                stack.push(curr);
                i += 1;
            } else if (stack.peek() < 0 && curr > 0) {
                // negative at top of stack and next number is positive
                // no collision ! one goes left and the other goes right. weird
                stack.push(curr);
                i += 1;
            } else if (Math.abs(stack.peek()) > Math.abs(curr)) {
                i += 1;
            } else if (Math.abs(stack.peek()) < Math.abs(curr)) {
                stack.pop();
            } else {
                stack.pop();
                i += 1;
            }
        }
        

        int size = stack.size();
        int[] answer = new int[size];
        int index = size - 1;
        while (!stack.isEmpty()) {
            int num = stack.pop();
            answer[index] = num;
            index -= 1;
        }

        return answer;
    }
}