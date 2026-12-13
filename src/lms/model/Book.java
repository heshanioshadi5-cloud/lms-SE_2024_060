package lms.model;

public class Book extends LibraryItem implements Reservable {
    private String author;
    private Member reservedBy;

    public Book(String id, String title, String author) {
        super(id, title);
        setAuthor(author);
        this.reservedBy = null;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        this.author = author;
    }

    public Member getReservedBy() {
        return reservedBy;
    }

    @Override
    public void reserve(Member m) {
        if (m == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        if (isReserved()) {
            System.out.println(getTitle() + " is already reserved by " + reservedBy.getName() + ".");
            return;
        }
        this.reservedBy = m;
        System.out.println(getTitle() + " reserved by " + m.getName());
    }

    @Override
    public void cancelReservation() {
        if (!isReserved()) {
            System.out.println(getTitle() + " is not currently reserved.");
            return;
        }
        System.out.println("Reservation cancelled for " + getTitle() + " (was reserved by " + reservedBy.getName() + ")");
        this.reservedBy = null;
    }

    @Override
    public boolean isReserved() {
        return this.reservedBy != null;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * 10.0;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", author='" + author + "', reserved=" + isReserved() + "}";
    }
}