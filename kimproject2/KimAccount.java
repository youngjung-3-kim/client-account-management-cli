package kimproject2;

/**
 * IS 607 Java Project 2
 * Creating KimAccount.java according to the assignment instruction.
 * Connects accountID with KimTest class and referring customer. 
 * 
 * @author Youngjung Kim
 * Date Submitted November 3, 2026
 */
public class KimAccount {
    private String accountID;
        // Stores the identifier assigned to this account.
    private KimClient customer;
        // Refers to the owner of this account.

    /**
     * Stores the accountID received from the user input.
     * 
     * @param accountID user input from KimTest
     */ 
    public void setAccountID(String accountID) {
	this.accountID = accountID;
    }
    
    /**
     * Stores the client as reference.
     * 
     * @param customer the customer associated with this account.
     */
    public void setCustomer(KimClient customer) {
	this.customer = customer;
    }

    public String getAccountID() {
	return accountID;
    }
    public KimClient getCustomer() {
	return customer;
    }

    /**
     * Returns the account ID received from KimTest back to KimTest for output.
     * 
     * @return account ID
     */
    @Override
    public String toString() {
	return accountID;
    }
}