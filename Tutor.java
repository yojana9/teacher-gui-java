
/**
 * Write a description of class Tutor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Tutor extends Teacher {
    //creating attributes
 double Salary;
    private String Specialization;
    private String academicQualifications;
    private int perfomanceindex;
    private boolean isCertified;
    //declaring constructor 
    public Tutor(int TeacherId, String TeacherName, String Address, String WorkingType, String EmploymentStatus,
    int WorkingHours, double Salary, String Specialization, String AcademicQualification,
    int PerformanceIndex)//creating parameter
    {
        //calling constructor from class Teacher
        super(TeacherId, TeacherName, Address, WorkingType,EmploymentStatus);
        //calling setter method of class Teacher
        super.setWorkingHours(WorkingHours);
        //assigning attributes with parameter
        this.Salary = Salary;
        this.Specialization = Specialization;
        this.academicQualifications = AcademicQualification;
        this.perfomanceindex =PerformanceIndex;
        this.isCertified = false;
    }
    //describing getter method
    public double Salary() {
        return  Salary;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public String getAcademicQualification() {
        return academicQualifications;
    }

    public int getPerformanceIndex() {
        return perfomanceindex;
    }

    public boolean isCertified() {
        return isCertified;
    }
    //describing setter method to update Salary
    public void setSalary(double new_Salary, int new_performanceindex){
        if (new_performanceindex > 5 && getWorkingHours() > 20){
            double appraisal = 0;
            if (!isCertified && new_performanceindex >=5 && new_performanceindex <=7){
                appraisal = 0.05;
            }
            else if (new_performanceindex >=8 && new_performanceindex <=9){
                appraisal = 0.10;
            }
            else if (new_performanceindex == 10){
                appraisal = 0.20;
            }

            double newSalary = Salary + (appraisal * Salary);
            this.Salary = newSalary;
            this.perfomanceindex = new_performanceindex;
            this.isCertified = true;

        }else{
            System.out.println("Salary cannot be approved. Not eligible");            
        }
    }
    //describing removeTutor() method to verify if tutor is certified or not
    public void removeTutor(){
        if (!isCertified){
            this.Salary = 0;
            this.Specialization = "";
            this.academicQualifications = "";
            this.perfomanceindex = 0;
            this.isCertified = false;
        }
        else {
            isCertified = true;
            System.out.println("Tutor is certified , cannot remove ");

        }
    }
    //describing display() method to print output
    public void display(){
        super.display();

        if (isCertified){
            System.out.println("Salary: "+ Salary);
            System.out.println("Specialization: "+ Specialization);
            System.out.println("Academic Qualification: "+ academicQualifications);
            System.out.println("Perfomance Index: "+ perfomanceindex);                
        }
        
        System.out.println("*** new run tutor ****");

    }
}