class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int ast : asteroids) {
            boolean alive = true;

            while (alive && ast < 0 && !stack.isEmpty() && stack.peekLast() > 0) {
                int top = stack.peekLast();
                int incomingSize = -ast;

                if (top < incomingSize) {
                    stack.pollLast();
                } else if (top == incomingSize) {
                    stack.pollLast();
                    alive = false;
                } else {
                    alive = false;
                }
            }

            if (alive) {
                stack.addLast(ast);
            }
        }

        int[] result = new int[stack.size()];
        int i = 0;
        for (int val : stack) {
            result[i++] = val;
        }

        return result;
    }
}