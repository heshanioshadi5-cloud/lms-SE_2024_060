package lms.model;

public class Member implements Comparable<Member> {
    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowLimit;

    public Member(String memberId, String name, int maxBorrowLimit) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedCount = 0;
        this.maxBorrowLimit = maxBorrowLimit;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount) {
        this.borrowedCount = borrowedCount;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void setMaxBorrowLimit(int maxBorrowLimit) {
        this.maxBorrowLimit = maxBorrowLimit;
    }

    public void incrementBorrowedCount() {
        if (borrowedCount < maxBorrowLimit) {
            borrowedCount++;
        }
    }

    @Override
    public int compareTo(Member other) {
        if (other == null) {
            return 1;
        }
        int countComparison = Integer.compare(this.borrowedCount, other.borrowedCount);
        if (countComparison != 0) {
            return countComparison;
        }
        if (this.name != null && other.name != null) {
            int nameComparison = this.name.compareToIgnoreCase(other.name);
            if (nameComparison != 0) {
                return nameComparison;
            }
        }
        return this.memberId.compareToIgnoreCase(other.memberId);
    }

    @Override
    public String toString() {
        return "Member{id='" + memberId + "', name='" + name +
                "', borrowedCount=" + borrowedCount + ", maxBorrowLimit=" + maxBorrowLimit + "}";
    }
}