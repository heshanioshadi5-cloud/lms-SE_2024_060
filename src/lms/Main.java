package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Member;
import lms.model.Staff;
import lms.model.Student;
import lms.service.Library;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("B001", "Clean Code", "Robert C. Martin");
        Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
        DVD d1 = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine m1 = new Magazine("M001", "Tech Monthly", 45);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);
        library.addItem(m1);

        Student student = new Student("S001", "Alice");
        Staff staff = new Staff("ST001", "Bob");

        library.addMember(student);
        library.addMember(staff);

        System.out.println();
        library.printAllLateFees(3);

        System.out.println();
        library.streamIfPossible(d1);
        library.streamIfPossible(b1);
        library.streamIfPossible(m1);

        System.out.println("\n--- Loan & Return Test ---");
        b1.loan(student);
        b1.loan(staff);
        b2.loan(student);
        d1.loan(student);
        m1.loan(student);
        b1.returnItem();
        m1.loan(student);

        System.out.println("\n--- Reservation Test ---");
        b2.reserve(staff);
        System.out.println("Is Effective Java reserved? " + b2.isReserved());
        b2.reserve(student);
        b2.cancelReservation();
        System.out.println("Is Effective Java reserved after cancel? " + b2.isReserved());

        System.out.println("\n--- Sorted Members (by borrowedCount) ---");
        List<Member> sortedMembers = library.getSortedMembers();
        for (Member member : sortedMembers) {
            System.out.println(member);
        }
    }
}