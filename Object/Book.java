package Object;

/**
 * Book 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class Book {
    private String title;
    private String author;
    private int bookID;
    private Loan loanRef;

    public Book(String title, String author, int bookID) {
        this.title = title;
        this.author = author;
        this.bookID = bookID;
        this.loanRef = null;
    }

    public boolean loanAbleCheck() {
        return this.loanRef == null;
    }

    public void setLoanRef(Loan loanRef) {
        this.loanRef = loanRef;
    }

    public Loan getLoanRef() {
        return this.loanRef;
    }

    public String getTitle() {
        return this.title;
    }

    public int getBookID() {
        return this.bookID;
    }

    public String getAuthor() {
        return this.author;
    }
}
