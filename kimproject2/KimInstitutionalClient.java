package kimproject2;

/**
 * IS 607 Java Project 2
 * Creating KimInstitutionalClient.java according to the assignment instruction.
 * Stores the client information only for institutional client from user input from KimTest.
 * Extends KimClient to use the common client information and methods.
 *
 * @author Youngjung Kim
 * Date Submitted: November 3, 2026
 */
public class KimInstitutionalClient extends KimClient {
    private String kimContactPersonName;
        // Stores the name of the contact person of the institutional client.

    /**
     * Stores the name of the contact person of the institutional client.
     * @param kimContactPersonName stores the contact person's name.
     */
    public void setContactPersonName(String kimContactPersonName) {
    	this.kimContactPersonName = kimContactPersonName;
    }

    public String getContactPersonName() {
    	return kimContactPersonName;
    }

    /**
     * Returns the contact person's name for the institutional client.
     * Calls super.toString() to return common client information from KimClient.
     * 
     * @return the name of the contact person of the institutional client and information from KimClient.
     */
    @Override
    public String toString() {
    	return kimContactPersonName + "\n"
            + super.toString();
    }
}
