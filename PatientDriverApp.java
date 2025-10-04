import java.util.*;

/*
 * Class: CMSC203 202620
 * Instructor: Gary Thai
 * Description: Gather's patients information and prints that along all three procedures.
 * Due: 10/03
 * Platform/compiler: Visual Studio
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Daniel Pham
*/

public class PatientDriverApp 
{
     /**
     * Main asks for patient information, creates Patient and Procedure objects,
     * displays them, and prints   total charges.
     */
    public static void main(String[] args) 
    {
        // Variables to hold patient information

        String FirstName = "";
        String MiddleName = "";
        String LastName = "";
        String Address = "";
        String City = "";
        String State = "";
        String ZIP = "";
        String PhoneNumber = "";
        String EmergencyContactName = "";
        String EmergencyContactNumber = "";
        Scanner input = new Scanner(System.in);
        // Prompt user for patient information

        System.out.println("Please enter your first name: ");
        FirstName = input.nextLine();

        System.out.println("Please enter your middle name (or press Enter if none): ");
        MiddleName = input.nextLine();

        System.out.println("Please enter your last name: ");
        LastName = input.nextLine();

        System.out.println("Please enter your street address: ");
        Address = input.nextLine();

        System.out.println("Please enter your city: ");
        City = input.nextLine();

        System.out.println("Please enter your state: ");
        State = input.nextLine();

        System.out.println("Please enter your ZIP code: ");
        ZIP = input.nextLine();

        System.out.println("Please enter your phone number: ");
        PhoneNumber = input.nextLine();

        System.out.println("Please enter the emergency contact's full name: ");
        EmergencyContactName = input.nextLine();

        System.out.println("Please enter the emergency contact's phone number: ");
        EmergencyContactNumber = input.nextLine();

        // Create patient and procedures

        Patient newPatient = new Patient(FirstName, MiddleName,LastName,Address,City,State,ZIP,PhoneNumber,EmergencyContactName,EmergencyContactNumber);
        Procedure procedure1 = new Procedure("Physical Exam", "10/04/2025","Dr.Irvine",3250.0);
        Procedure procedure2 = new Procedure("X-Ray", "10/10/2025","Dr.Irvine",5541.25);
        Procedure procedure3 = new Procedure("Blood Test", "10/15/2025","Dr.Smith",1400.95);

         // Display patient and procedures

        displayPatient(newPatient);
        displayProcedure(procedure1);
        displayProcedure(procedure2);
        displayProcedure(procedure3);

        // Display total charges

        System.out.println("Total Charges: $" + calculateTotalCharges(procedure1,procedure2,procedure3));




        System.out.println("Student Name: Daniel Pham");
        System.out.println("MC#: M21211595");
        System.out.println("Due Date: 10/03/2025");
        input.close();


    }
     /**
     * Displays patient information.
     * @param currentPatient the Patient object to display
     */
    public static void displayPatient(Patient currentPatient)
    {
        System.out.println(currentPatient.toString());
    }
     /**
     * Displays procedure information.
     * @param currentProcedure the Procedure object to display
     */
    public static void displayProcedure(Procedure currentProcedure)
    {
        System.out.println(currentProcedure.toString());
    }

    /**
     * Calculates total charges for three procedures.
     * @param currentProcedure1 the first procedure
     * @param currentProcedure2 the second procedure
     * @param currentProcedure3 the third procedure
     * @return the sum of the three charges
     */
    public static double calculateTotalCharges(Procedure currentProcedure1,Procedure currentProcedure2, Procedure currentProcedure3)
    {
        return currentProcedure1.getCharges() + currentProcedure2.getCharges() + currentProcedure3.getCharges();
    }


}
