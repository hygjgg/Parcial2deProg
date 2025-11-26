public class Stack {
    private LinkedList history;

    public Stack() {
        history = new LinkedList();
    }

    public void push(Loan loan) {
        history.addBook(loan.getBook());
    }

    public Loan pop() {
        if (history.isEmpty()) {
            throw new IllegalStateException("No hay préstamos para deshacer");
        }
        Book book = history.getBook(history.getSize() - 1);
        history.removeBook(book);
        return new Loan(book);
    }

    public Loan peek() {
        if (history.isEmpty()) {
            return null;
        }
        Book book = history.getBook(history.getSize() - 1);
        return new Loan(book);
    }
}
