public class ScholarshipStudent {
    private double scholarshipAmount;
    private String scholarshipName;

public ScholarshipStudent(String name, String major, String email, String phone, double scholarshipAmount, String scholarshipName){

    //use pur parent/super for it's attributes
    super(name, major, email, phone);
    this.scholarshipAmount = scholarshipAmount;
    this.scholarshipName = scholarshipName;

}//ends our constructor



}//ends our scholarshipStudent class
