class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();

        for (String s : tokens) {
            stack.push(s);
        }

        return calc(stack);
    }

    public int calc(Stack<String> stack) {
        ArrayList<Integer> nums = new ArrayList<>();
        String op;
        // while(!stack.isEmpty()){
        op = stack.pop();
        int num2 = Integer.parseInt(stack.pop());
        String tmp = stack.peek();
        int num1;
        if (tmp.equals("+") || tmp.equals("-") || tmp.equals("*") || tmp.equals("/")) {
            num1 = calc(stack);
        } else {
            num1 = Integer.parseInt(stack.pop());
        }
        return (switch (op) {
            case "+"-> num1+num2;
            case "-"-> num1-num2;
            case "*"-> num1*num2;
            case "/"-> num1/num2;
            default -> 0;
                
        });

        // }
    }
}
