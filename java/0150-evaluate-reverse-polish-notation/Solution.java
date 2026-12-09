class Solution {
    public int evalRPN(String[] tokens) {

        int[] stack = new int[tokens.length];
        int top = -1;

        for (String token : tokens) {

            if (token.length() > 1 || Character.isDigit(token.charAt(0))) {
                stack[++top] = Integer.parseInt(token);
            } 
            else {
                int b = stack[top--];
                int a = stack[top--];

                switch (token) {
                    case "+":
                        stack[++top] = a + b;
                        break;

                    case "-":
                        stack[++top] = a - b;
                        break;

                    case "*":
                        stack[++top] = a * b;
                        break;

                    case "/":
                        stack[++top] = a / b;
                        break;
                }
            }
        }
        return stack[top];
    }
}