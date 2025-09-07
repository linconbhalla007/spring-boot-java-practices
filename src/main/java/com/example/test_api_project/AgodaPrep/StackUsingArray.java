package com.example.test_api_project.AgodaPrep;

 class Stack {
   private int [] stack;
   private int top;
   private int capacity;

    public Stack(int size) {
        this.stack = new int[size];
        this.top = -1;
        this.capacity = size;
    }

    public void push(int value){
        if(isFull()){
            System.out.println("Stack Overflow! Cannot add " + value);
            return;
        }
        stack[++top]=value;
        System.out.println(value + " pushed to stack.");
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Stack is empty.");
            return -1;
        }
        return stack[top--];
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return stack[top];
    }
    public boolean isEmpty() {
        return top == -1;
    }
    private boolean isFull() {
        return top==capacity-1;
    }
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}


public class StackUsingArray {
    public static void main(String[] args) {
        Stack stack = new Stack(5); // Create a stack with capacity 5

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element is: " + stack.peek());

        System.out.println("Popped element is: " + stack.pop());

        stack.printStack();

        stack.push(40);
        stack.push(50);
        stack.push(60); // Stack will be full here
        stack.push(70); // This will show a stack overflow message

        stack.printStack();
    }
}
