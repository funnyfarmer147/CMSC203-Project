public class Patient 
/*
 * Class: CMSC203 202620
 * Instructor: Gary Thai
 * Description: Patients information
 * Due: 10/03
 * Platform/compiler: Visual Studio
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Daniel Pham
*/


{
    // Patient fields

    private String FirstName = "";
    private String MiddleName = "";
    private String LastName = "";
    private String Address = "";
    private String City = "";
    private String State = "";
    private String ZIP = "";
    private String PhoneNumber = "";
    private String EmergencyContactName = "";
    private String EmergencyContactNumber = "";


     /**
     * Default constructor — creates an empty patient.
     */
    public Patient()
    {

    }
    
    /**
     * constructor initialize only name fields.
     *
     * @param first  the first name
     * @param middle the middle name
     * @param last   the last name
     */
    public Patient(String first, String middle, String last)
    {
        FirstName = first;
        MiddleName = middle;
        LastName = last;
    }
    /**
     * Constructor initialize all patient fields.
     *
     * @param first             first name
     * @param middle            middle name
     * @param last              last name
     * @param street            street address
     * @param city              city
     * @param state             state
     * @param zip               ZIP code
     * @param number            phone number
     * @param contactName       emergency contact name
     * @param contactNumber     emergency contact number
     */
    public Patient(String first, String middle, String last, String street, String city, String state, String zip, String number, String contactName, String contactNumber)
    {
        FirstName = first;
        MiddleName = middle;
        LastName = last;
        Address = street;
        City = city;
        State = state;
        ZIP = zip;
        PhoneNumber = number;
        EmergencyContactName = contactName;
        EmergencyContactNumber = contactNumber;
    }
    /** @return the patient first name */

    public String getFirstName()
    {
        return FirstName;
    }
    /** @return the patient middle name */

    public String getMiddleName()
    {
        return MiddleName;
    }
    /** @return the patient last name */

    public String getLastName()
    {
        return LastName;
    }
    /** @return the patient address  */

    public String getAddress()
    {
        return Address;
    }
    /** @return the patient city */

    public String getCity()
    {
        return City;
    }
    /** @return the patient state */

    public String getState()
    {
        return State;
    }
    /** @return the patient ZIP code */

    public String getZIP()
    {
        return ZIP;
    }
    /** @return the patient phone number */

    public String getNumber()
    {
        return PhoneNumber;
    }
    /** @return the emergency contact name */

    public String getEmergencyContactName()
    {
        return EmergencyContactName;
    }
    /** @return the emergency contact phone number */

        public String getEmergencyContactNumber()
    {
        return EmergencyContactNumber;
    }
    
     /**
     * Set the patient's first name
     * @param firstName new first name
     */
    public void setFirstName(String firstName) {
        FirstName = firstName;
    }
     /**
     * Set the patient's middle name
     * @param middleName new middle name
     */

    public void setMiddleName(String middleName) {
        MiddleName = middleName;
    }

    /**
     * Set the patient's last name
     * @param lastName new last name
     */
    public void setLastName(String lastName) {
        LastName = lastName;
    }

     /**
     * Set the street address
     * @param address new street address
     */
    public void setAddress(String address) {
        Address = address;
    }

    /**
     * Set the city
     * @param city new city
     */
    public void setCity(String city) {
        City = city;
    }

    /**
     * Set the state
     * @param state new state
     */
    public void setState(String state) {
        State = state;
    }

     /**
     * Set the ZIP code
     * @param zip new ZIP code
     */
    public void setZIP(String zip) {
        ZIP = zip;
    }

    /**
     * Set the phone number
     * @param phoneNumber new phone number
     */
    public void setNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

     /**
     * Set the emergency contact's name
     * @param emergencyContactName new emergency contact name
     */
    public void setEmergencyContactName(String emergencyContactName) {
        EmergencyContactName = emergencyContactName;
    }

    /**
     * Set the emergency contact's phone number
     * @param emergencyContactNumber new emergency contact number
     */
    public void setEmergencyContactNumber(String emergencyContactNumber) {
        EmergencyContactNumber = emergencyContactNumber;
    }


    /**
     * Builds  full name, first, middle, and last names
     * @return formatted full name
     */
    public String buildFullName()
    {
        return FirstName + " " + MiddleName + " " + LastName;
    }

    /**
     * Builds a full address string
     * @return formatted address
     */
    public String buildAddress()
    {
        return Address + " " + City + " " + State + " " + ZIP;
    }
    /**
     * Builds emergency contact info
     * @return emergency contact name and number
     */
    public String buildEmergencyContact ()
    {
        return EmergencyContactName + " " + EmergencyContactNumber;
    }
    
    /**
     * Returns a formatted, representation of the patient suitable for printing
     * @return formatted patient information
     */
    public String toString()
    {
       return "Patient info:\n"
         + "    Name: " + buildFullName() + "\n"
         + "    Address: " + buildAddress() + "\n"
         + "    Emergency Contact: " + buildEmergencyContact() + "\n\n";

      
    }
}
