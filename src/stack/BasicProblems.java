package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class BasicProblems {
    // get middle element of stack
    static int middleOfStack(Deque<Integer> stack,int count , int size){
        if(count == (size/2)){
            return stack.peek();
        }
        stack.pop();
        count++;
        return middleOfStack(stack,count,size);
    }

    // insert at bottom of stack
    static Deque<Integer> insAtBottom(Deque<Integer> stack,int value){
        if(stack.isEmpty()){
            stack.push(value);
            return stack;
        }
        int el = stack.peek();
        stack.pop();
        insAtBottom(stack,value);
        stack.push(el);
        return stack;
    }

    // traversal
    static void traverse(Deque<Integer> stack){
        if(stack.isEmpty()){
            return;
        }
        int el = stack.peek();
        System.out.println(el);
        stack.pop();
        traverse(stack);
    }

    // reverse a stack
    static void reverse(Deque<Integer> oldStack,Deque<Integer> newStack){
        if(oldStack.isEmpty()){
            return;
        }
        int el = oldStack.peek();
        oldStack.pop();
        newStack.push(el);
        reverse(oldStack,newStack);
    }
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        Deque<Integer> newStack = new ArrayDeque<>();
        reverse(stack,newStack);
        traverse(newStack);
//        stack = insAtBottom(stack,99);
//        traverse(stack);
//        int middle = middleOfStack(stack,0,stack.size());
//        System.out.println("Middle of stack = " + middle);

    }
}
