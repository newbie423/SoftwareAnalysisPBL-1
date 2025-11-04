package Object;
import java.util.Date;

/**
 * Loan 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */

public class Loan {
    private Date borrowDate;
    private Date returnDate;

    private Book bookRef;
    private Borrower borrowerRef;

    public Loan(Borrower borrowerRef, Book bookRef) {
        this.borrowerRef = borrowerRef;
        this.bookRef = bookRef;
        this.borrowDate = new Date();
        
        this.bookRef.setLoanRef(this);
        this.borrowerRef.addLoanRef(this);
    }

    public Book getBookRef() { return this.bookRef; }

    public Borrower getBorrowerRef() { return this.borrowerRef; }

    public Date getBorrowDate() { return this.borrowDate; }

    public Date getReturnDate() { return this.returnDate; }

    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
}

