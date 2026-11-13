public class LinkedListTest {
    private static void printListTest(LinkedList list) {
        System.out.println(list.getHead());
        for (int i = 0; i < list.getLength(); i++) {
            System.out.printf("%d ", list.getElement(i));
        }
        System.out.println();
    }
    
    public static void main(String []args) {
        LinkedList list = new LinkedList();
        list.addElement(0, 5);
        printListTest(list);

        list.addElement(0, 3);
        printListTest(list);

        list.addElement(2, 4);
        printListTest(list);

        list.addElement(2,1);
        printListTest(list);

        list.deleteElement(0);
        printListTest(list);

        list.deleteElement(1);
        printListTest(list);
    }
}
