public class Stack<T> {
    
    // Внутренняя структура для хранения элементов стека
    private static class Node<T> {
        private final T data;
        private Node<T> next;
        
        public Node(T data) {
            this.data = data;
        }
    }
    
    // Поле вершины стека
    private Node<T> top;
    
    // Метод добавления элемента в стек
    public void push(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
    }
    
    // Метод удаления верхнего элемента стека
    public T pop() throws EmptyStackException {
        if(isEmpty()) throw new EmptyStackException();
        T poppedItem = top.data;
        top = top.next;
        return poppedItem;
    }
    
    // Проверка пустоты стека
    public boolean isEmpty() {
        return top == null;
    }
    
    // Класс исключения для пустой операции pop()
    public static class EmptyStackException extends RuntimeException {
        public EmptyStackException() {
            super("The stack is empty.");
        }
    }
}

// Простое приложение для демонстрации работы стека
class Main {
    public static void main(String[] args) {
        Stack<Integer> myStack = new Stack<>();
        
        System.out.println("Pushing elements...");
        myStack.push(10);   // Добавляем элемент 10
        myStack.push(20);   // Добавляем элемент 20
        myStack.push(30);   // Добавляем элемент 30

        try {
            while (!myStack.isEmpty()) {  // Пока стек не пуст
                int value = myStack.pop();  // Извлекаем верхний элемент
                System.out.println(value);  // Печать извлеченного значения
            }
        } catch(Stack.EmptyStackException e) {
            System.err.println(e.getMessage());
        }
    }
}