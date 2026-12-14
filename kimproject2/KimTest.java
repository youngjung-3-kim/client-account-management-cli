package kimproject2;

import java.util.Scanner;

/**
 * IS 607 Java Project 2
 * Creating KimTest.java according to the assignment instruction.
 * Reads user inputs of four accounts for two clients. (two individual, two institutional)
 * and prints each client's information from KimIndividualClient and KimInstitutionalClient using toString().
 * 
 * @author Youngjung Kim
 * Date Submitted: November 3, 2026
 */
public class KimTest {
    /**
     * Creates the client and account objects, collects and stores user input,
     * connects the objects, and prints the individual client before the
     * institutional client.
     * 
     * @param args command-line arguments; not used by this program
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
            // Reads input lines from keyboard.

        KimIndividualClient kimIndividual = new KimIndividualClient();
            // Refers to the individual client.
        KimInstitutionalClient kimInstitutional = new KimInstitutionalClient();
            // Refers to the institutional client.

        KimAccount kimAccount1 = new KimAccount();
        KimAccount kimAccount2 = new KimAccount();
            // Refers to the two individual account.
        KimAccount kimAccount3 = new KimAccount();
        KimAccount kimAccount4 = new KimAccount();
            // Refers to the two institutional account.
        
        String accountID;
        String clientID, stAddress, city, zip, email;
        String firstName, lastName;
        String contactPerson;
            /*
             * accountID: Holds an account ID to pass to its setter.
             * clientID: Holds the current client's ID.
             * stAddress: Holds the current client's street address.
             * city: Holds the current client's city and state.
             * zip: Holds the current client's ZIP code as a string.
             * email: Holds the current client's email address.
             * firstName: Holds the individual client's first name.
             * lastName: Holds the individual client's last name.
             * contactPerson: Holds the institutional client's contact person name.
             */
        
        // Prints prompts to read the individual client's information.
        System.out.println("Enter individual client information:");

        System.out.print("First name: ");
        firstName = scnr.nextLine();
        System.out.print("Last name: ");
        lastName = scnr.nextLine();
        System.out.print("Client ID: ");
        clientID = scnr.nextLine();
        System.out.print("Street address: ");
        stAddress = scnr.nextLine();
        System.out.print("City and state (example: Rockville, MD): ");
        city = scnr.nextLine();
        System.out.print("ZIP code: ");
        zip = scnr.nextLine();
        System.out.print("Email: ");
        email = scnr.nextLine();

        // Stores the individual client's information until printed out.
        kimIndividual.setFirstName(firstName);
        kimIndividual.setLastName(lastName);
        kimIndividual.setClientID(clientID);
        kimIndividual.setStreetAddress(stAddress);
        kimIndividual.setCity(city);
        kimIndividual.setZip(zip);
        kimIndividual.setEmail(email);
        
        
        // Prints prompts to read the institutional client's information.
        System.out.println("\nEnter institutional client information:");

        System.out.print("Contact person: ");
        contactPerson = scnr.nextLine();
        System.out.print("Client ID: ");
        clientID = scnr.nextLine();
        System.out.print("Street address: ");
        stAddress = scnr.nextLine();
        System.out.print("City and state (example: Baltimore, MD): ");
        city = scnr.nextLine();
        System.out.print("ZIP code: ");
        zip = scnr.nextLine();
        System.out.print("Email: ");
        email = scnr.nextLine();

        // Stores the institutional client's information until printed out.
        kimInstitutional.setContactPersonName(contactPerson);
        kimInstitutional.setClientID(clientID);
        kimInstitutional.setStreetAddress(stAddress);
        kimInstitutional.setCity(city);
        kimInstitutional.setZip(zip);
        kimInstitutional.setEmail(email);
        
        // Prints prompts to read account IDs.
        System.out.println("\nEnter account information:");

        System.out.print("Individual client - first account ID: ");
        accountID = scnr.nextLine();
        kimAccount1.setAccountID(accountID);

        System.out.print("Individual client - second account ID: ");
        accountID = scnr.nextLine();
        kimAccount2.setAccountID(accountID);

        System.out.print("Institutional client - first account ID: ");
        accountID = scnr.nextLine();
        kimAccount3.setAccountID(accountID);

        System.out.print("Institutional client - second account ID: ");
        accountID = scnr.nextLine();
        kimAccount4.setAccountID(accountID);

        
        kimIndividual.addAccount(kimAccount1);
        kimIndividual.addAccount(kimAccount2);
        kimInstitutional.addAccount(kimAccount3);
        kimInstitutional.addAccount(kimAccount4);
            // Adds two accounts to each account.

        kimAccount1.setCustomer(kimIndividual);
        kimAccount2.setCustomer(kimIndividual);
        kimAccount3.setCustomer(kimInstitutional);
        kimAccount4.setCustomer(kimInstitutional);
            // Sets the clients to accounts.

        System.out.println("\nINDIVIDUAL CLIENT:");
        System.out.println(kimIndividual.toString());

        System.out.println("\nINSTITUTIONAL CLIENT:");
        System.out.println(kimInstitutional.toString());
            // Prints the result output in the required order.
    }
}
