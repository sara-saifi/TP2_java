public enum Loanstatus{
    ONGOING,
    RETURNED,
    LATE;

    public boolean isActive() {
        return this == ONGOING || this == LATE;
    }

    public boolean canTransitionTo(Loanstatus next) {
        if (this == ONGOING) {
            return next == RETURNED || next == LATE;
        } else if (this == LATE) {
            return next == RETURNED;
        }
        return false;
    }
}
