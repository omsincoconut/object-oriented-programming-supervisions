/*
A stack is a data structure that handle the following
- push in an element
- pop the head (latest-pushed existing element)
- get the value of the head
That is, it is a last-in first-out (LIFO) data structure.
*/

public class Stack {
    private LinkedList list;

    public Stack() {
        this.list = new LinkedList();
    }

    public void push(int value) {
        list.addElement(0, value);
    }

    public void pop() {
        list.deleteElement(0);
    }

    public int top() {
        return list.getHead();
    }

    public int getLength() {
        return list.getLength();
    }
}
