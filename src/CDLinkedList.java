/*
In this particular type of LinkedList, each node points to both the next and
the previous. However, now the tail's next node points to the head and the
head's previous node points to the tail.
Making this list one continuous circle...as the name implies.
 */
// Exception for whenever an empty list is being accessed.
import java.util.NoSuchElementException;

// <E> is a generic type parameter, allows for any object to be stored.
public class CDLinkedList<E>{

    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<E> head;
    private int size;

    // Constructor method to initialize an empty LinkedList
    public CDLinkedList() {
        // Head node starts as null because the list is empty.
        head = null;
        size = 0;
    }

    // Method to return size of the LinkedList
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /*
    Remove all elements from the list by dropping the head reference, and then letting
    the Java garbage collector take care of the rest of the nodes.
     */
    public void clear() {
        head = null;
        size = 0;
    }

    // Add a new node at the head of the list, then that node becomes the new head.
    public void addFirst(E data) {
        if (data == null) throw new IllegalArgumentException("Data can't be null");
        Node<E> newNode = new Node<>(data);

        // Case: Head node points to itself
        if (isEmpty()) {
            // Both 'next' and 'prev' point to itself
            newNode.next = newNode.prev = newNode;
            head = newNode;
        } else {
            // Head's prev = tail in CDLinkedList
            Node<E> tail = head.prev;

            /*
            Logic to reroute nodes:
            newNode.next, points to current head
            newNode.prev, points to current tail
             */
            newNode.next = head;
            newNode.prev = tail;

            /*
            Logic to keep circular structure in LinkedList:
            head.prev = newNode, head's prev now points to new node
            tail.next = newNode, tail's next now points to new node
             */
            head.prev = newNode;
            tail.next = newNode;

            // Update as new head node, or else list will fall apart.
            head = newNode;
        }
        size++;
    }

    //Add a new node at the end of the list, then that node becomes the new tail.
    public void addLast(E data) {
        if (data == null) throw new IllegalArgumentException("Data can't be null");
        Node<E> newNode = new Node<>(data);

        if (isEmpty()) {
            newNode.next = newNode.prev = newNode;
            head = newNode;
        } else {
            Node<E> tail = head.prev;

            newNode.next = head;
            newNode.prev = tail;

            tail.next = newNode;
            head.prev = newNode;
        }
        size++;
    }

    // Removes and returns the current head, and makes the second node the new head.
    public E removeFirst() {
        if (isEmpty()) throw new NoSuchElementException("The list is empty");

        // Store a reference to the current head to be removed.
        Node<E> toRemove = head;
        // Save data to return after successful removal
        E data = toRemove.data;

        // Case: Only one node exists, list will become empty.
        if (size == 1) {
            // Set head to null, allow Java to clean up the rest.
            head = null;
        } else {
            Node<E> tail = head.prev;
            Node<E> newHead = head.next;

            tail.next = newHead;
            newHead.prev = tail;

            // Clean up the removed pointers and update head reference.
            toRemove.next = toRemove.prev = null;
            head = newHead;
        }
        size--;
        return data;
    }

    // Removes and returns the current tail, and makes the second-to-last node the new tail.
    public E removeLast() {
        if (isEmpty()) throw new NoSuchElementException("The list is empty");
        // Retrieve current tail and save it to return after removal
        Node<E> tail = head.prev;
        E data = tail.data;

        if (size == 1) {
            head = null;
        } else {
            Node<E> newTail = tail.prev;

            newTail.next = head;
            head.prev = newTail;

            tail.next = tail.prev = null;
        }
        size--;
        return data;
    }

    /*
    Method to insert a new element at a specified index in the LinkedList, along with
    logic to shift elements at and after one position forward after insertion.
     */
    public void insertAt(int index, E data) {
        if (data == null) throw new IllegalArgumentException("Data can't be null");

        // Validate index range of list
        if (index < 0 || index > size) throw new
                IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        if (index == 0) {
            // Call addFirst method for insertion at the head.
            addFirst(data);
            return;
        } else if (index == size) {
            // Call addLast method for insertion at the tail
            addLast(data);
            return;
        } else {
            // Holds node currently at target index
            Node<E> current;
            /*
             Optimized traversal logic: If index is in the first half travel forward from
             the head. If index is in the second half, traverse from the tail.
             */
            if (index <= size / 2) {
                current = head;
                // Iterate forwards from head until target index is reached.
                for (int i = 0; i < index; i++)
                    current = current.next;
            } else {
                current = head.prev;
                // Iterate backwards from tail until target indexed is reached.
                for (int i = size; i > index; i--)
                    current = current.prev;
            }

            // Current node is the node at the insertion position, right before newNode.
            Node<E> prevNode = current.prev;
            // Create a new node for insertion
            Node<E> newNode = new Node<>(data);

            newNode.next = current;
            newNode.prev = prevNode;

            prevNode.next = newNode;
            current.prev = newNode;

            size++;
        }
    }

    // Returns element at specified index, but doesn't remove it.
    public E get(int index) {
        if (index < 0 || index >= size) throw new
                IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        // Holds the node found at target index
        Node<E> current;

        // Optimized traversal logic
        if (index <= size / 2) {
            current = head;
            for (int i = 0; i < index; i++)
                current = current.next;
        } else {
            current = head.prev;
            for (int i = size - 1; i > index; i--)
                current = current.prev;
        }
        // Return the data, but DO NOT remove it
        return current.data;
    }

    // Method to return data to the user in an easily legible format as a string.
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LinkedList [");
        if (isEmpty()) {
            sb.append("size = 0");
        } else {
            sb.append("size = ").append(size).append(", ");
            sb.append("data = [");
            Node<E> current = head;
            for (int i = 0; i < size; i++) {
                sb.append(current.data);
                if (i != size - 1) sb.append(", ");
                current = current.next;
            }
            sb.append("]");
        }
        sb.append("]");
        return sb.toString();
    }

    /*
    Method to traverse the list forwards starting the head at a given amount,
    and returning each element passed.
     */

    public void traverseForward(int steps) {
        if (isEmpty()) {
            System.out.println("The list is empty");
            return;
        }
        Node<E> current = head;
        for (int i = 0; i < steps; i++) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    /*
    Method to traverse the list backwards starting the tail at a given amount,
    and returning each element passed.
     */
    public void traverseBackward(int steps) {
        if (isEmpty()) {
            System.out.println("The list is empty");
            return;
        }

        Node<E> current =  head.prev;
        for (int i = 0; i < steps; i++) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }

}
