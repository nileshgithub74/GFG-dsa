class myStack {
  int top;
  int capacity;
  int[] arr;

  public myStack(int n) {
    // Define Data Structures
    top = -1;
    capacity = n;
    arr = new int[n];
  }

  public boolean isEmpty() {
    // check if the stack is empty

    return (top == -1) ? true : false;
  }

  public boolean isFull() {
    // check if the stack is full
    return (top == capacity - 1) ? true : false;
  }

  public void push(int x) {
    // Inserts x at the top of the stack

    if (top == capacity - 1) {
      return;
    }
    top++;
    arr[top] = x;
  }

  public void pop() {
    // Removes an element from the top of the stack
    if(top == -1){
        return ;
    }
    int x = arr[top];
    top--;
  }

  public int peek() {
    // Returns the top element of the stack
    if(top == -1){
        return -1 ;
    }
    return arr[top];
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna