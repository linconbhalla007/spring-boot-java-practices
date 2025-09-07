package com.example.test_api_project.AgodaPrep;

public class StackLinkedList {
    public static void main(String[] args) {
        StackL stack = new StackL(); // Create a stack

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element is: " + stack.peek());

        System.out.println("Popped element is: " + stack.pop());

        stack.printStack();

        stack.push(40);
        stack.push(50);

        stack.printStack();

    }
}
class StackNode{
    int data;
    StackNode next;

    public StackNode(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackL{
    private StackNode top;

    public StackL(){
        this.top=null;
    }

    public void push(int val){
        StackNode newNode = new StackNode(val);
        newNode.next = top;
        top =newNode;
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Stack is empty.");
            return -1;
        }
        int poppedValue = top.data;
        top = top.next; // Move the top pointer to the next node
        return poppedValue;
    }

    // Method to return the top element of the stack without removing it
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return top.data;
    }

    // Method to check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Method to print all elements of the stack
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack elements:");
        StackNode current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
