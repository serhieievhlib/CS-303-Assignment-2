public class Main {
    public static void main(String[] args) {
        //Test
        System.out.println("IntStack Test");
        IntStack stack = new IntStack();

        //test isEmpty on emptystack
        System.out.println("Is empty: " + stack.isEmpty());

        //push numbers in stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        //test size
        System.out.println("Size: " + stack.size());

        //test pop
        System.out.println("Pop: " + stack.pop());

        //test peek
        System.out.println("Peek: " + stack.peek());

        //test average
        System.out.println("Average: " + stack.average());

        //test isEmpty after operations
        System.out.println("Is empty: " + stack.isEmpty());

/*
        //Test
        SingleLinkedList<Integer> list = new SingleLinkedList<>();
        //test for empty list
        System.out.println("Is empty: " + list.isEmpty());

        //add elements
        list.addFirst(10);
        list.addFirst(20);
        list.addLast(30);
        list.addLast(40);

        //test getFirst and getLast
        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        //test insert at index
        list.insert(2, 99);
        System.out.println("Find 99 at index: " + list.find(99)); // 2

        //test remove by index
        System.out.println("Remove index 2: " + list.remove(2));
        System.out.println("Find 99 after remove: " + list.find(99));

        //test removeFirst and removeLast
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("removeLast: " + list.removeLast());

        //test out of bounds
        System.out.println("Remove index 99: " + list.remove(99));

        //test isEmpty
        System.out.println("Is empty: " + list.isEmpty());
*/

    }
}