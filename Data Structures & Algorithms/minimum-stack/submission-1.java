class MinStack {
    private Stack orderedStack;
    private Stack stack;

    public MinStack() {
        stack = new Stack();
        orderedStack = new Stack();
    }

    public void push(int val) {
        // add to min stack
        stack.push(val);
        addMin(val);
    }

    public void pop() {
        // remove from min stack
        removeMin((int) stack.pop());
    }

    public int top() {
        return (int) stack.peek();
    }

    public int getMin() {
        return (int) orderedStack.peek();
    }

    private void addMin(int val) {
        // System.out.println("ADDMIN" + val);
        if (orderedStack.isEmpty()) {
            orderedStack.push(val);
            return;
        }
        Stack temp = new Stack();
        while (!orderedStack.isEmpty() && (int) orderedStack.peek() < val) {
            // System.out.println(orderedStack.peek());
            temp.push(orderedStack.pop());
        }
        orderedStack.push(val);
        while (!temp.isEmpty()) {
            orderedStack.push(temp.pop());
        }
    }

    private void removeMin(int val) {
        Stack temp = new Stack();
        while ((int) orderedStack.peek() != val) {
            temp.push(orderedStack.pop());
        }
        orderedStack.pop();
        while (!temp.isEmpty()) {

            orderedStack.push(temp.pop());
        }
    }
}
