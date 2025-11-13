import java.time.LocalDate;
import java.util.*;

public class Library {
    private final List<Book> books = new ArrayList<Book>();
    private final List<Member> members = new ArrayList<Member>();
    private final List<Loan> loans = new ArrayList<Loan>();

    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("Livre nul");
        books.add(book);
    }

    public void registerMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Membre nul");
        members.add(member);
    }

    public Loan loanBook(Book book, Member member) {
        Loan loan = new Loan(book, member, LocalDate.now(), LocalDate.now().plusDays(14));
        loans.add(loan);
        return loan;
    }

    public List<Loan> getCurrentLoans() {
        List<Loan> active = new ArrayList<Loan>();
        for (Loan l : loans) {
            if (l.getStatus().isActive()) {
                active.add(l);
            }
        }
        return Collections.unmodifiableList(active);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }
}
