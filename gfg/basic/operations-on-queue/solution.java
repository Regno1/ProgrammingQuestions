class MyQueue {
     Queue<Integer> q;
     int rear;
    public MyQueue() {
        // code here
        q= new LinkedList<Integer>();
        rear=-1;
    }

    public void enqueue(int x) {
        // code here
        q.add(x);
        rear=x;
    }

        
    public void dequeue() {
        // code here
        q.poll();
            if (q.isEmpty()) {
                rear = -1;
            }
    }
        

    public int getFront() {
        // code here
        return q.isEmpty()?-1:q.peek();
        
    }

    public int getRear() {
        // code here
        return q.isEmpty()?-1:rear;
    }

        
    public boolean isEmpty() {
        // code here
        return q.isEmpty();
    }

    public int size() {
        // code here
        return q.size();
    }
}