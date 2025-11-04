import java.util.HashMap;
import java.util.ArrayList;
import java.util.Date;
import Object.*;

/**
 * Librarian 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class LibraryApplication {
    private HashMap<String, Borrower> borrowersDB = null;
    private HashMap<Integer, Book> booksDB = null;
    private ArrayList<Loan> loansDB = null;

    LibraryApplication(){
        this.borrowersDB = new HashMap<String, Borrower>(); // TreeSet으로 변경
        this.booksDB = new HashMap<Integer, Book>();
        this.loansDB = new ArrayList<Loan>();
    }
    
    public void registBorrower(Borrower borrower) {
        borrowersDB.put(borrower.getName(), borrower);
        System.out.println(borrower.getName() + "이 이용자 등록 됨");
    }

    public void registBook(Book book) {
        booksDB.put(book.getBookID(), book);
        System.out.println(book.getTitle() + "이 책 등록 됨");
    }

    public void printBorrowAbleBook(){
        for(Book book : this.booksDB.values()){
            if(book.loanAbleCheck()){
                System.out.println("대출 가능 도서 목록");
                System.out.println(book.getTitle());
            }
        }
    }
    
    public void printLoanBook(){
        System.out.println("대출중인 도서 목록");
        for(Book book : this.booksDB.values()){
            if(book.loanAbleCheck() == false){
                System.out.println();
            }
        }
    }

    // 책 대출
    public void borrowBook(String borrowerName, int bookID) {
        Borrower borrower = borrowersDB.get(borrowerName);
        Book book = booksDB.get(bookID);

        if (borrower == null || book == null) {
            System.out.println("X 대출 실패 - 대출자 또는 도서가 존재하지 않음");
            return;
        }

        if (!borrower.loanAbleCheck()) { // 대출 중인 책이 이미 10권 이상 일때
            System.out.println("X 대출실패 - " + borrowerName + "는 책을 더 이상 대출 할 수 없음");
            return;
        }

        if (!book.loanAbleCheck()) { // 다른 누군가가 이미 대출중 일때
            System.out.println("X 대출 실패 - " + book.getTitle() + "는 " + book.getLoanRef().getBorrowerRef().getName() + "가 이미 대출중임");
            return;
        }
     
        Loan loan = new Loan(borrower, book); // Loan객체 생성 대출 일시와 서로간의 참조는 생성자에서 자동으로 이루어짐

        this.loansDB.add(loan);
        
        System.out.println("O 대출 성공 - " + borrower.getName() + "는 " + book.getTitle() + "를 대출함");
    }

    // 책 반납
    public void returnBook(int bookID) {
        Book book = booksDB.get(bookID); // 책의 객체를 가져오기

        if (book == null) { // 책이 없으면 등록이 않되어 있다는 뜻임
            System.out.println("X 반납 실패 - " + bookID + "에 대한 책이 등록되어 있지 않음");
            return;
        }

        Loan loan = book.getLoanRef(); // 책이 대출 되어 있다면 Loan객체가, 대출 되어 있지 않으면 null이 있음
        if (loan == null) {
            System.out.println("X 반납 실패 - " + book.getTitle() + "이 대출 상태가 아님");
            return;
        }

        Borrower borrower = loan.getBorrowerRef();

        // === 반납 처리 ===
        loan.setReturnDate(new Date());
        book.setLoanRef(null); // 책의 대출 상태 해제

        // Borrower의 대출 목록에서 해당 loan 제거
        if(borrower != null){
            borrower.getLoanRefs().remove(loan);
        }

        System.out.println("O 반납 성공 - " + borrower.getName() + "이 " + book.getTitle() + "를 반납함");
    }
}
