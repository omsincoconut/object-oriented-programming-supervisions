public class LinkedList {
    private ListNode head;
    private int length;

    public LinkedList() {
        this.head = null;
        this.length = 0;
    }

    private ListNode getNthNode(int n) {
        if (n < 0 || n >= getLength()) {
            throw new ArrayIndexOutOfBoundsException("List index out of bounds");
        }

        ListNode cur = head;
        for (int i = 0; i < n; i++) {
            if (cur != null) cur = cur.getNext();
        }
        return cur;
    }

    public int getLength() {
        return this.length;
    }

    public int getElement(int position) {
        if (position < 0 || position >= getLength()) {
            throw new ArrayIndexOutOfBoundsException("List index out of bounds");
        }

        return getNthNode(position).getValue();
    }

    public void addElement(int position, int value) {
        if (position < 0 || position > getLength()) {
            throw new ArrayIndexOutOfBoundsException("List index out of bounds");
        }

        if (position > 0) {
            ListNode prev = getNthNode(position-1);
            ListNode next = prev.getNext();
            ListNode cur = new ListNode(value, next);
            prev.setNext(cur);
        } else {
            ListNode cur = new ListNode(value, this.head);
            this.head = cur;
        }

        this.length++;
    }

    public void deleteElement(int position) {
        if (position < 0 || position >= getLength()) {
            throw new ArrayIndexOutOfBoundsException("List index out of bounds");
        }

        if (position > 0) {
            ListNode prev = getNthNode(position-1);
            if (position < getLength() - 1) prev.setNext(prev.getNext().getNext());
            else prev.setNext(null);
        } else {
            this.head = getNthNode(0).getNext();
        }

        this.length--;
    }

    public int getHead() {
        return getElement(0);
    }

    public boolean detectCycle() {
        if (this.head == null) return false;
        return this.head.detectCycle();
    }
}
