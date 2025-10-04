public class Procedure 
/*
 * Class: CMSC203 202620
 * Instructor: Gary Thai
 * Description:  Patients Procedure Data
 * Due: 10/03
 * Platform/compiler: Visual Studio
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Daniel Pham
*/


{
        // Procedure fields

    private String ProcedureName = "";
    private String ProcedureDate = "";
    private String Practitioner = "";
    private double Charges = 0;

     /**
     *  creates an empty procedure
     */
    public Procedure()
    {

    }

     /**
     * initialize name and date only
     *
     * @param name the procedure name
     * @param date the procedure date
     */
    public Procedure(String name, String date)
    {
        ProcedureName = name;
        ProcedureDate = date;
    }
     /**
     *  initialize all procedure fields
     *
     * @param name        the procedure name
     * @param date        the procedure date
     * @param practitioner the practitioner performing the procedure
     * @param charges     the charge amount for the procedure
     */
    public Procedure(String name, String date, String practitioner, double charges)
    {
        ProcedureName = name;
        ProcedureDate = date;
        Practitioner = practitioner;
        Charges = charges;
    }
     /** @return the procedure name */
   
    public String getProcedureName() {
        return ProcedureName;
    }
    /** @return the procedure date */

    public String getProcedureDate() {
        return ProcedureDate;
    }
    /** @return the practitioner name */

    public String getPractitioner() {
        return Practitioner;
    }
    /** @return the charge amount */

    public double getCharges() {
        return Charges;
    }
    /**
     * Set the procedure name
     * @param procedureName new procedure name
     */
    public void setProcedureName(String procedureName) {
        ProcedureName = procedureName;
    }
    /**
     * Set the procedure date
     * @param procedureDate new procedure date
     */
    public void setProcedureDate(String procedureDate) {
        ProcedureDate = procedureDate;
    }
    /**
     * Set the practitioner name
     * @param practitioner new practitioner
     */
    public void setPractitioner(String practitioner) {
        Practitioner = practitioner;
    }
    /**
     * Set the charge amount
     * @param charges new charge amount (should be non-negative)
     */
    public void setCharges(double charges) {
        Charges = charges;
    }

    /**
     * Returns a formatted, representation of the patient suitable for printing
     * @return formatted patient information
     */
    public String toString()
    {
       return "        Procedure: " + ProcedureName + "\n"
         + "        ProcedureDate=" + ProcedureDate + "\n"
         + "        Practitioner=" + Practitioner + "\n"
         + "        Charge=" + Charges + "\n\n";

      
    }
}
