import Object.*;

/**
 * Librarian 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class Librarian {
    public static void main(String[] args) {
        LibraryApplication app = new LibraryApplication();

        System.out.println("이용자 등록 테스트");
        app.registBorrower(new Borrower("김철수"));
        app.registBorrower(new Borrower("김덕배"));
        app.registBorrower(new Borrower("Kevin"));
        app.registBorrower(new Borrower("Mike"));
        System.out.println();

        System.out.println("이용자 등록 테스트");
        app.registBook(new Book("Java Programming", "홍길동", 1));
        app.registBook(new Book("Data Structures", "이순신", 2));
        app.registBook(new Book("Python Programming", "Dennis", 3));
        app.registBook(new Book("Data Structures", "Alice", 4));
        System.out.println();

        System.out.println("대출 가능 책 목록 출력 테스트");
        app.printBorrowAbleBook();
        System.out.println();

        System.out.println("대출 수행 테스트");
        app.borrowBook("김덕배", 2);
        app.borrowBook("김철수", 3);
        app.borrowBook("Mike", 2);
        System.out.println();

        System.out.println("대출후 대출 가능 책 목록 출력 테스트");
        app.printBorrowAbleBook();
        System.out.println();
        
        System.out.println("반납 수행 테스트");
        app.returnBook(2);
        app.returnBook(1); // 아무도 빌린적이 없음
        System.out.println();
    }
}











