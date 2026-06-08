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
                switch(tokens[i]){
                    case "+" -> res = b+a;
                    case "-" -> res = b-a;
                    case "*" -> res = b*a;
                    default -> res = b/a;
                }
                stack.push(res);
            }
        }
        return stack.peek();
    }
}
