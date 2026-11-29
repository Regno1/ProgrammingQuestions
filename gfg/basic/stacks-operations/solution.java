class MyStack {
    // Define your stack
    Stack<Integer> s=new Stack<>(); 
    

    public void push(int x) {
        // code here
        s.push(x);
        
    }

    public void pop() {

        s.pop();
        // code here
        
    }

        
    public int peek() {
        // code here
        return s.peek();
    }
        

    public int getSize() {
        // code here
        return s.size();
    }

    public boolean isEmpty() {
        // code here
        return s.isEmpty();
    }
}