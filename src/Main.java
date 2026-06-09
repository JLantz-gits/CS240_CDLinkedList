public class Main {
    public static void main(String[] args) {
        CDLinkedList<Integer> list = new CDLinkedList<>();

        System.out.println("Initial: " + list);

        list.addFirst(10);
        list.addLast(20);
        list.addLast(30);

        System.out.println("After adding: " + list);

        System.out.print("Move forward 5 spaces: ");
        list.traverseForward(5);
        System.out.print("Move backward 5 spaces: ");
        list.traverseBackward(5);

        list.addLast(40);
        list.addLast(50);
        System.out.println("After adding: " + list);

        int removeFront = list.removeFirst();
        System.out.println("After removing: " + removeFront + ", List: " + list);

        int removeBack = list.removeLast();
        System.out.println("After removing: " + removeBack + ", List: " + list);

        list.insertAt(1, 99);
        System.out.println("After inserting(1, 99): " + list);

        System.out.println("get (0) = " + list.get(0));
        System.out.println("get (1) = " + list.get(1));
        System.out.println("get(size-1) = " + list.get(list.size() - 1));

        list.clear();
        System.out.println("After clearing the list: " + list);

        list.addFirst(13);
        System.out.println("After adding(13): " + list);
        System.out.println("size = " + list.size());

        System.out.print("Move forward 3 spaces: ");
        list.traverseForward(3);
        System.out.print("Move backward 3 spaces: ");
        list.traverseBackward(3);

        list.clear();
        System.out.println("Final clearing of the list: " + list.size());
    }
}
