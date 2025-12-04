package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class CustomStack<T> {

    public static void main(String[] args) {
        CustomStack<Integer> stk = new CustomStack<>();
        stk.push(1);
        stk.push(2);
        stk.push(3);
    }

    Queue<T> qu = new LinkedList<>();

    public void push(T x) {
        int size = qu.size();
        qu.add(x);

        // Move all previously added elements behind the new element
        for (int i = 0; i < size; i++) {
            qu.add(qu.remove());
        }
    }

    public T pop() {
        int lastElement = qu.size();
        return qu.remove();
    }
}
