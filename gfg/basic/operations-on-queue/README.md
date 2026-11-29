# Queue Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Implement a class myQueue that supports following operations:

- void enqueue(int x): Insert an element x at the end of the queue.
- void dequeue(): Remove the element from the front of the queue.
- int getFront(): Return the element at the front of the queue.
- int getRear(): Return the element at the rear end of the queue.
- bool isEmpty(): Return true if the queue is empty, otherwise false.
- int size(): Return the number of elements currently in the queue.

There will be a sequence of q queries queries[][]. The queries are represented in numeric form:

- 1 x - Call enqueue(x)
- 2 - Call dequeue()
- 3 - Call getFront()
- 4 - Call getRear()
- 5 - Call isEmpty()
- 6 - Call size()

The driver code will process the queries, call the corresponding functions, and print the outputs of getFront(), getRear(), isEmpty(), size() operations. You only need to implement the above six functions.

 **Examples:** 

```
Input: queries[][] = [[1 1], [1 7], [1 8], [2], [3], [4], [5], [6]]
Output: [7, 8, false, 2]
Explanation: Operations on queue will process as follows:
  • enqueue(1) in the queue.
  • enqueue(7) in the queue.
  • enqueue(8) in the queue.
  • dequeue(), 1 will be removed from the queue.
  • getFront(), return 7.
  • getRear(), return 8.
  • isEmpty(), queue is non-empty; i.e. return false.
  • size(), queue currently contains two elements, return 2.
```

```
Input: queries[][] = [[5], [1 3], [1 6], [4]]
Output: [true, 6]
Explanation: Operations on queue will process as follows:
  • isEmpty(), queue is empty; i.e. return true.
  • enqueue(3) in the queue.
  • enqueue(6) in the queue.
  • getRear(), return 6.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T17:30:01.508Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/operations-on-queue/1)