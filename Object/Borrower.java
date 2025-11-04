package Object;
import java.util.ArrayList;

/**
 * Borrower 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */

public class Borrower {
    private String name;
    private ArrayList<Loan> loanRefs = new ArrayList<Loan>();

    public Borrower(String name) {
        this.name = name;
    }
    
    public void addLoanRef(Loan loanRef) {
        this.loanRefs.add(loanRef);
    }
    
    public ArrayList<Loan> getLoanRefs() {
        return this.loanRefs;
    }
    
    public boolean loanAbleCheck() {
        return this.loanRefs.size() < 10; // 10권까지 가능
    }

    public String getName() {
        return this.name;
    }
    
    public void removeLoanRef(Loan loanRef) {
        this.loanRefs.remove(loanRef);
    }
}
