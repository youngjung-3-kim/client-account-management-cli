package kimproject2;

/**
 * IS 607 Java Project 2
 * Creating KimIndividualClient.java according to the assignment instruction.
 * Stores the client information only for individual client from user input from KimTest.
 * Extends KimClient to use the common client information and methods.
 *
 * @author Youngjung Kim
 * Date Submitted: November 3, 2026
 */
public class KimIndividualClient extends KimClient {
    private String kimFirstName;
        // Stores the individual client's first name.
    private String kimLastName;
        // Stores the individual client's last name.

    /**
     * Stores the individual client's first name.
     * @param kimFirstName stores the first name.
     */
    public void setFirstName(String kimFirstName) {
    	this.kimFirstName = kimFirstName;
    }
    /**
     * Stores the individual client's last name.
     * @param kimLastName stores the last name
     */
    public void setLastName(String kimLastName) {
    	this.kimLastName = kimLastName;
    }

    public String getFirstName() {
    	return kimFirstName;
    }
    public String getLastName() {
    	return kimLastName;
    }

    /**
     * Returns the first and last name of the individual client.
     * Calls super.toString() to return common client information from KimClient.
     * 
     * @return the individual client's full name and information from KimClient.
     */
    @Override
    public String toString() {
    	return kimFirstName + ", " + kimLastName + "\n"
                + super.toString();
    }
}
