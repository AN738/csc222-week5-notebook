public class ScholarshipStudent extends Student {
    private double scholarshipAmount;
    private String scholarshipName;

public ScholarshipStudent(String name, String major, String email, String phone, double scholarshipAmount, String scholarshipName){

    //use pur parent/super for it's attributes
    super(name, major, email, phone);
    this.scholarshipAmount = scholarshipAmount;
    this.scholarshipName = scholarshipName;

}//ends our constructor

    //Creates an overload constructor in case no phone
    public ScholarshipStudent(
            String name,
            String major,
            String email,
            double scholarshipAmount,
            String scholarshipName

    ) {
        super(name, major, email); // defaults phone to "N/A"
        this.scholarshipAmount = scholarshipAmount;
        this.scholarshipName = scholarshipName;
    } // end constructor ScholarshipStudent(... without phone ...)

    @Override
    public void displayStudent() {
        System.out.println("Type: Scholarship Student");
        super.displayStudent(); // prints base Student info
        System.out.println("Scholarship Name: " + scholarshipName);
        System.out.println("Scholarship Amount: " + scholarshipAmount);
        System.out.println("----------------------");
    } // end displayStudent (override)

}//ends our scholarshipStudent class