import java.time.LocalDate;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private Loanstatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null) {
            throw new IllegalArgumentException("Valeurs null interdites");
        }
        if (!dueDate.isAfter(loanDate)) {
            throw new IllegalArgumentException("dueDate doit être après loanDate");
        }
        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = Loanstatus.ONGOING;
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public Loanstatus getStatus() { return status; }

    public void setStatus(Loanstatus newStatus) {
        if (newStatus == null || !this.status.canTransitionTo(newStatus)) {
            throw new IllegalStateException("Transition non autorisée");
        }
        this.status = newStatus;
    }

    public boolean isLate() {
        if (status == Loanstatus.RETURNED) return false;
        return LocalDate.now().isAfter(dueDate);
    }

    @Override
    public String toString() {
        return "Loan [book=" + book + ", member=" + member + ", loanDate=" + loanDate +
                ", dueDate=" + dueDate + ", status=" + status + "]";
    }
}
