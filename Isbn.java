import java.util.Objects;

public final class Isbn {
    private final String value;

    public Isbn(String value) {
        if (value == null || !value.matches("\\d{13}")) {
            throw new IllegalArgumentException("ISBN invalide : doit contenir 13 chiffres");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Isbn)) return false;
        Isbn other = (Isbn) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
