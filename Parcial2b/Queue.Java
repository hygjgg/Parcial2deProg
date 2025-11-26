public class Queue {
    private LinkedList queue;

    public Queue() {
        queue = new LinkedList();
    }

    public void enqueue(Book book) {
        queue.addBook(book);
    }

    public Book dequeue() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("No hay libros en espera");
        }
        Book book = queue.getBook(0); 
        queue.removeBook(book);
        return book;
    }

    public Book peek() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.getBook(0); 
    }
}
