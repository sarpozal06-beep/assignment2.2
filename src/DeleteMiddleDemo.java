public class DeleteMiddleDemo {
    public static void main(String[] args) {
        System.out.println("=== Delete Middle Node Demo ===");
        System.out.println();

        SinglyLinkedList list1 = new SinglyLinkedList();
        for (int value : new int[]{1, 2, 3, 4, 5}) list1.add(value);
        System.out.println("Original List 1:");
        list1.display();
        list1.deleteMiddle();
        System.out.println("After deleting middle:");
        list1.display();
        System.out.println();

        SinglyLinkedList list2 = new SinglyLinkedList();
        for (int value : new int[]{10, 20, 30, 40, 50, 60}) list2.add(value);
        System.out.println("Original List 2:");
        list2.display();
        list2.deleteMiddle();
        System.out.println("After deleting middle:");
        list2.display();
        System.out.println();

        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.add(999);
        System.out.println("Original List 3:");
        list3.display();
        list3.deleteMiddle();
        System.out.println("After deleting middle:");
        list3.display();
    }
}
