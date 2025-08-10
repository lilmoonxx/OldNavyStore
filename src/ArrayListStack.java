import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ArrayListStack<T> implements StackInterface<T> {
    protected ArrayList<T> elements;
    private int limit;

    public ArrayListStack() {
        elements = new ArrayList<T>();
    }
    
    public void push(T element) {
        elements.add(element);
    }
    
    public T pop() {
        if (isEmpty()) {
            throw new StackUnderflowException("Pop attempted on an empty stack.");
        } else {
        
            T topElement = elements.get(elements.size() - 1);
            
            elements.remove(elements.size() - 1);
            
            return topElement;
        }
    }
    
    public T top() {
        T topOfStack = null;
        if (isEmpty()) {
            throw new StackUnderflowException("Top attempted on an empty stack.");
        } else {
            topOfStack = elements.get(elements.size() - 1);
        }
        return topOfStack;
    }
    
    public boolean isEmpty() {
        return (elements.size() == 0);
    }
    
    public boolean isFull() {
        return false;
    }
    
    public int size() {
        return elements.size();
    }
    
    @Override
    public String toString() {
        return "ArrayListStack Elements=\n" + elements + ", limit= " + limit + "]";
    }
    
    public void popTop() {
        if (isEmpty()) {
            throw new StackUnderflowException("PopTop attempted on an empty stack.");
        } else {
            elements.remove(elements.size() - 1);
        }
    }
    
    public T popSwap() {
        if (size() < 2) {
            throw new StackUnderflowException("PopSwap attempted on a stack with less than 2 elements.");
        }
        T topElement = top();
        T secondTopElement = elements.get(elements.size() - 2);
        elements.remove(elements.size() - 1);
        elements.set(elements.size() - 1, secondTopElement);
        return topElement;
    }
    
    public void clear() {
        elements.clear();
    }
    
    public ArrayListStack(int limit) {
        elements = new ArrayList<>(limit);
        this.limit = limit;
    }
    
    public void push(int i, String string, String string2, double d, int j, String string3, String string4) {
        
    }
    
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (T element : elements) {
            if (element instanceof Item) {
                Item item = (Item) element;
                totalPrice += item.getPrice() * item.getQuantity();
            }
        }
        return totalPrice;
    }
    
    public void sellItem(int id, int quantity) {
        ArrayListStack<T> tempStack = new ArrayListStack<>();
        
        while (!isEmpty()) {
            T element = pop();
            if (element instanceof Item) {
                Item item = (Item) element;
                if (item.getId() == id) {
                    if (item.getQuantity() >= quantity) {
                        item.setQuantity(item.getQuantity() - quantity);
                        System.out.println("Successful sale: " + quantity + " units of item with ID " + id + " have been sold.");
                        if (item.getQuantity() > 0) {
                            tempStack.push(element);
                        }
                    } else {
                        System.out.println("Error: Not enough quantity available for sale.");
                        tempStack.push(element);
                    }
                } else {
                    tempStack.push(element);
                }
            } else {
                tempStack.push(element);
            }
        }

        while (!tempStack.isEmpty()) {
            push(tempStack.pop());
        }
    }
    
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int currentIndex = size() - 1;
            
            @Override
            public boolean hasNext() {
                return currentIndex >= 0;
            }
            
            @Override
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                // The following line is invalid and will cause an error
                // It seems you were trying to access an array that was not initialized
                T[] array = null;
                T element = (T) array[currentIndex];
                currentIndex--;
                return element;
            }
        };
    }
}