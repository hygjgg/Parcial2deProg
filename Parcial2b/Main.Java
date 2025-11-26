public class Main {
    public static void main(String[] args) {
        
        Library library = new Library("Biblioteca Central");
        Book book1 = new Book("Libro 1", "1234567890", "Autor 1", 2020);
        Book book2 = new Book("Libro 2", "0987654321", "Autor 2", 2021);

        library.addBook(book1);
        library.addBook(book2);

        book1.lend();
        System.out.println(book1.getTitle() + " prestado: " + book1.isAvailable());

        book1.returnBook();
        System.out.println(book1.getTitle() + " disponible: " + book1.isAvailable());

        Stack loanHistory = new Stack();
        loanHistory.push(new Loan(book1));
        Loan lastLoan = loanHistory.pop();
        System.out.println("Último préstamo deshecho: " + lastLoan.getBook().getTitle());

        Queue bookQueue = new Queue();
        bookQueue.enqueue(book1);
        bookQueue.enqueue(book2);
        Book firstBookInQueue = bookQueue.dequeue();
        System.out.println("Primer libro procesado: " + firstBookInQueue.getTitle());
    }
}
