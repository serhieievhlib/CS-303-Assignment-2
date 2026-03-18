import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * a stack of integers backed by an ArrayList.
 * the end of the ArrayList represents the top of the stack.
 * pop and peek methods throw EmptyStackException if stack is empty.
 */
public class IntStack {

    private ArrayList<Integer> list = new ArrayList<>();

    /**
     * returns true if stack has no numbers.
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * returns number of integers in the stack.
     * @return size of stack
     */
    public int size() {
        return list.size();
    }

    /**
     * pushes value onto top of stack.
     * @param number the integer to push
     */
    public void push(int number) {
        list.add(number);              //push to top
    }

    /**
     * removes and returns top element.
     * @return the top integer
     * @throws EmptyStackException if stack is empty
     */
    public int pop() {
        if (isEmpty()) throw new EmptyStackException();
        int top = list.get(list.size() - 1);    //save popped value
        list.remove(list.size() - 1);     //remove from end
        return top;
    }

    /**
     * returns top int/number without removing it.
     * @return the top integer
     * @throws EmptyStackException if stack is empty
     */
    public int peek() {
        if (isEmpty()) throw new EmptyStackException();
        return list.get(list.size() - 1);        //takes top number without removing
    }

    /**
     * returns average of all numbers currently in the stack.
     * @return average as double, 0.0 if stack is empty
     */
    public double average() {
        if (isEmpty()) return 0.0;
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);                  // add each number to sum
        }
        return (double) sum / list.size();        // uses to double for decimal result
    }
}