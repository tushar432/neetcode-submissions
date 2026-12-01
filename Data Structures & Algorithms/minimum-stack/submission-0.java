class MinStack {

    private Stack<Integer> p = new Stack<>();

    private Stack<Integer> s = new Stack<>();


    public MinStack() {
        
    }
    
    public void push(int val) {
        p.push(val);
        if(s.isEmpty()) {
            s.push(val);
        }else if(!s.isEmpty() && val < s.peek()) {
            s.push(val);
        }else {
            s.push(s.peek());
        }
    }
    
    public void pop() {
        p.pop();
        s.pop();
    }
    
    public int top() {
        return p.peek();
    }
    
    public int getMin() {
        return s.peek();
    }
}
