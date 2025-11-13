import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book = new Book(new Isbn("9026"), "gszhj", "hshhc bbhh", 2025);
        Member member = new Member(1, "Alice Dupont", new Email("alice@exemple.com"), LocalDate.now());

        library.addBook(book);
        library.registerMember(member);

        Loan loan = library.loanBook(book, member);

        System.out.println(loan);
        
        System.out.println("Est en retard ? " + loan.isLate());
    }
}
