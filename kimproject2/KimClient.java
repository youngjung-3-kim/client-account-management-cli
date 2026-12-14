package kimproject2;

/**
 * IS 607 Java Project 2
 * Creating KimClient.java according to the assignment instruction.
 * Stores the client information from user input from KimTest.
 * Parent class of KimIndividualClinet and KimInstitutionalClient in inheritance relationship. 
 *
 * @author Youngjung Kim
 * Date Submitted: November 3, 2026
 */
public class KimClient {
    private String kimClientID;
        // Stores client ID of the customer.
    private String kimStreetAddress;
        // Stores the client's street address.
    private String kimCity;
        // Stores the client's city and state together, such as Rockville, MD.
    private String kimZip;
        // Stores the client's ZIP code as a string.
    private String kimEmail;
        // Stores the client's email address.
    private KimAccount[] kimAccounts = new KimAccount[2];
        // Stores two accounts of one client as an array.

    /**
     * Stores the client ID from input.
     * 
     * @param kimClientID stores the client ID.
     */
    public void setClientID (String kimClientID) {
	this.kimClientID = kimClientID;
    }
    /**
     * Stores the client's street address.
     * 
     * @param kimStreetAddress stores the street address.
     */
    public void setStreetAddress(String kimStreetAddress) {
    	this.kimStreetAddress = kimStreetAddress;
    }
    /**
     * Stores the client's city and state as one input (e.g. Rockville, MD)
     * @param kimCity stores the city and state.
     */
    public void setCity (String kimCity) {
    	this.kimCity = kimCity;
    }
    /**
     * Stores the client's zip code as string.
     * @param kimZip stores the zip code.
     */
    public void setZip(String kimZip) {
    	this.kimZip = kimZip;
    }
    /**
     * Stores the client's email address.
     * @param kimEmail stores email address.
     */
    public void setEmail(String kimEmail) {
    	this.kimEmail = kimEmail;
    }

    public String getClientID () {
    	return kimClientID;
    }
    public String getStreetAddress() {
    	return kimStreetAddress;
    }
    public String getCity() {
    	return kimCity;
    }
    public String getZip() {
    	return kimZip;
    }
    public String getEmail() {
    	return kimEmail;
    }
    
    private int accountCount = 0;
        // Counts the number of accounts to store in an array.
    /**
     * Stores accounts from input in the same array.
     * 
     * @param kimAccounts Stores the account object.
     */
    public void addAccount(KimAccount kimAccounts) {
    	if (accountCount < this.kimAccounts.length) {
            this.kimAccounts[accountCount] = kimAccounts;
            ++accountCount;
        }
    }
    public KimAccount[] getAccounts() {
    	return kimAccounts;
    }

    /**
     * Returns the client information such as client ID,
     * street address with city, state, and zip, and email
     * followed by two associated account ID.
     * 
     * @return stored client information and two account id's.
     */
    @Override
    public String toString() {
    	return kimClientID + "\n"
            + kimStreetAddress + "\n"
            + kimCity + " " + kimZip + "\n"
            + kimEmail + "\n"
            + kimAccounts[0].toString() + "\n"
            + kimAccounts[1].toString();
    }
}