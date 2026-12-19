public class Member extends User{
    private int borrowedBooksCount;
    private final int MAX_BORROW_LIMIT=5;

    @Override
    public void displayDashboard() {
        System.out.println("display");
    }

    @Override
    public boolean canBorrowBooks() {
        return false;
    }
}
