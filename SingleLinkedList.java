import java.util.NoSuchElementException;

public class SingleLinkedList<T> {
    private Node<T> head;//ref to first node
    private Node<T> tail;//ref to last node
    private int size;//size of list

    private static class Node<T> {
        T data; //stored data
        Node<T> next;//refference to next node

        Node(T item) {//constractor for new node
            this.data = item;//data you enter
            this.next = null;//reference to next node null
        }
    }
    public boolean isEmpty() {
        return head == null;
    }//check if first node refference to anything
    /**
     add new node to the front of the list
     if list empty makes new node tail and head
     @param data item we add
     */
    public void addFirst(T data) {//method to add node at begginning
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {//check if list empty
            tail = newNode;//list empty new node is tail
        }
        newNode.next = head;//new node wired to head
        head = newNode;//head is new node
        size++;//increment size
    }

    /**
     * this method adds new node to end of the list
     *updates the head and tail in case list was empty
     * increments size
     * @param data item we add
     */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            tail = newNode;
            head = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    /*
    Returns data from first node in list
    returns "list empty exception if list empty
     */
    public T getFirst() {
        if (isEmpty()) throw new NoSuchElementException("List is empty");//check if list empty throws exception
        return head.data;
    }
    /*
    Returns last node data from the list
    returns "list empty exception if list empty
     */
    public T getLast() {
        if (isEmpty()) throw new NoSuchElementException("List is empty");//check if list empty throws exception
        return tail.data;
    }
    /**
     Method removes last element from list
     returns data from removed node
     @return removedData
     @throws NoSuchElementException is list is empty

     */
    public T removeLast() {
        if (isEmpty()) throw new NoSuchElementException("List is empty");//check if list empty throws exception
        T removedData = tail.data; //saces data before removing
        if (head == tail) {//in case if there only one node in list, resets both pointers of head and tail
            head = null;
            tail = null;
            size--;
            return removedData;
        }
        Node<T> current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        tail = current;
        return removedData;
    }
    /**
     * removes and returns the first node in the list
     * moves head forward
     * @return the data from the removed node
     * @throws NoSuchElementException if the list is empty
     */
    public T removeFirst() {
        if (isEmpty()) throw new NoSuchElementException("List is empty");//check if list empty throws exception
        T removedData = head.data;
        if (head == tail) {//in case if there only one node in list
            head = null;
            tail = null;
            size--;
            return removedData;
        }
        head = head.next;
        size--;
        return removedData;
    }
    /**
     * Inserts item at given index.
     * If index >= size inserts at end.
     * @param index position to insert at (0-based)
     * @param data  the item to insert
     */
    public void insert(int index, T data) {
        if (isEmpty() || index == 0) {//If index <= 0 inserts at front.
            addFirst(data);
            return;
        }
        if (index > size) {//index bigger thne size insert at end
            addLast(data);
            return;
        }
        Node<T> current = head;
        Node<T> newNode = new Node<>(data);
        for (int i = 0; i < index - 1; i++) {//triverse to node before an index
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }
    /**
     removes item at given index position
     reuses removeFirst/removeLast for case when nodes at edge
     @param index position to remove
     @return true if removed successfully, false if index out of bounds
     */
    public boolean remove(int index) {
        if (index < 0 || index > size - 1) {//index out of bounds
            return false;
        }
        if (index == 0) {//node at front
            removeFirst();
            return true;
        }
        if (index == size - 1) {//node at end
            removeLast();
            return true;
        }
        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
        size--;
        return true;
    }
    /**
     * Finds the first occurrence of the given item in the list.
     * Uses .equals() for value comparison, not reference comparison.
     * @param data the item we search for
     * @return index of first occurrence, or size if not found
     */
    public int find(T data){
        int count = 0;
        if (isEmpty()) {//check if list empty
            return size;//returns size
        }
        Node<T>current = head;
        while(current != null && !current.data.equals(data)){//triverse untill find node
            current= current.next;
            count++;
        }
        if(current==null) return size;//case if node not found after triversing
        return count;
    }
}