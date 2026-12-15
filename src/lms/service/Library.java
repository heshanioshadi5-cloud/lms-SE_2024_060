
package lms.service;

import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
import lms.model.Member;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {
    private List<LibraryItem> items;
    private List<Member> members;

    public Library() {
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("Added via addItem(LibraryItem): " + item.getTitle());
    }

    public void addItem(Book book) {
        items.add(book);
        System.out.println("Added via addItem(Book): " + book.getTitle());
    }

    public void addItem(DVD dvd) {
        items.add(dvd);
        System.out.println("Added via addItem(DVD): " + dvd.getTitle());
    }

    public void addItem(Magazine magazine) {
        items.add(magazine);
        System.out.println("Added via addItem(Magazine): " + magazine.getTitle());
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public List<Member> getSortedMembers() {
        List<Member> sorted = new ArrayList<>(members);
        Collections.sort(sorted);
        return sorted;
    }

    public void printAllLateFees(int daysLate) {
        System.out.println("Late fees if " + daysLate + " day(s) late");
        for (LibraryItem item : items) {
            double fee = item.calculateLateFee(daysLate);
            System.out.println(item.getTitle() + ": " + fee);
        }
    }

    public void streamIfPossible(LibraryItem item) {
        if (item instanceof DVD dvd) {
            System.out.println("Streaming \"" + dvd.getTitle() + "\" (" + dvd.getDurationMinutes() + " min)...");
        } else {
            System.out.println(item.getTitle() + " cannot be streamed it isn't a DVD.");
        }
    }
}