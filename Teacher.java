

/**
 * Write a description of class Teacher here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Teacher{
    //creating attributes
    private int teacherId;
    private String teacherName;
    private String Address;
    private String workingType;
    private String employmentStatus;
    private int  workingHours;
    
    //declaring constructor
    public Teacher(int TeacherId, String Teachername, String Address, String WorkingType, String EmploymentStatus)//creating parameter
    {
        //assigning attributes with parameter
        this.teacherName = Teachername;
        this.teacherId = TeacherId;
        this.Address = Address;
        this.workingType = WorkingType;
        this.employmentStatus =EmploymentStatus;
    }
    //describing getter methods
    public String getTeacherName() {
        return teacherName;
    }

    public int getTeacherId(){
        return teacherId;
    }

    public String getAddress() {
        return Address;
    }

    public String getWorkingType() {
        return workingType;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public int getWorkingHours() {
        return workingHours;
    }
    //describing setter methods
    public void setWorkingHours(int new_working_hour) {
        this.workingHours = new_working_hour;
    }
    //describing display() method which print output to user...
    public void display() {
        System.out.println("Teacher Name: " + teacherName);
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Address: " + Address);
        System.out.println("Working Type: " + workingType);
        System.out.println("Employment Status: " + employmentStatus);

        if (workingHours > 0) {
            System.out.println("Working Hours: " + workingHours);
        }
        else{
            System.out.println("Working Hours: Not assigned, please assign working hours first");
        }

    }
}
   
