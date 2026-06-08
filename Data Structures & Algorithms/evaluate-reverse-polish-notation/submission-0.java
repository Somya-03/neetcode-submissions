class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int res = 0;
        List<String> operats =
            List.of("+", "-", "*", "/");
        for (int i = 0; i < tokens.length; i++) {
            if (!operats.contains(tokens[i])) {
                System.out.println("Pushing into stack: "+Integer.valueOf(tokens[i]));
                stack.push(Integer.valueOf(tokens[i]));
            } else {
                int a = stack.pop();
                int b = stack.pop();
                if (tokens[i].equals("+")) {
                    res = b+a;
                } else if (tokens[i].equals("-")) {
                    res = b-a;
                } else if (tokens[i].equals("*")) {
                    res = b*a;
                } else {
                    res = b/a;
                }
                stack.push(res);
            }
        }
        return stack.peek();
    }
}
