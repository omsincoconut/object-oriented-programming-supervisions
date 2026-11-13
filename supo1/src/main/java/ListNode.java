public class ListNode {
    private int value;
    private ListNode next;

    public ListNode() {
        this.value = 0;
        this.next = null;
    }

    public ListNode(int value) {
        this.value = value;
        this.next = null;
    }

    public ListNode(int value, ListNode next) {
        this.value = value;
        this.next = next;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public ListNode getNext() {
        return this.next;
    }

    public void setNext(ListNode next) {
        this.next = next;
    }

    public boolean detectCycle() {
        ListNode hare = this, tortoise = this;
        do {
            if (hare != null) hare = hare.getNext();
            if (hare != null) hare = hare.getNext();
            if (tortoise != null) tortoise = tortoise.getNext();
        } while (
            hare != null
            && tortoise != null
            && hare != tortoise
        );

        return hare != null && tortoise != null;
    }
}
