
/**
 * Write a description of class Lecturer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Lecturer extends Teacher {
    //describing attributes
    private String Department;
    private int yearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;
    //declaring constructor
    public Lecturer(int TeacherId, String TeacherName, String Address, String WorkingType, String EmploymentStatus,
            String Department, int YearsOfExperience)//declaring parameter
            {
        //constructor method from class Teacher
        super(TeacherId, TeacherName, Address, WorkingType,EmploymentStatus);
        //calling setter method of class Teacher
        super.setWorkingHours(23);
        //assigning attributes with parameter
        this.Department = Department;
        this.yearsOfExperience = YearsOfExperience;
        this.gradedScore = 0;
        this.hasGraded = false;
    }
    //describing getter method
    public String getDepartment() {
        return Department;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public int getGradedScore() {
        return gradedScore;
    }

    public boolean hasGraded() {
        return hasGraded;
    }

    //describing setter method
    public void setGradedScore(int graded_score) {
        this.gradedScore = graded_score;
    }
    //describing gradeAssignment() method to grade Lecturer
    public void gradeAssignment(int graded_score, String Department, int YearsOfExperience) {
        if (!hasGraded && YearsOfExperience >= 5 && this.Department.equalsIgnoreCase(Department)) {
            if (graded_score >= 70) {
                this.gradedScore = graded_score;
                System.out.println("graded score A");
            } else if (graded_score >= 60) {
                this.gradedScore = graded_score;
            } else if (graded_score >= 50) {
                this.gradedScore = graded_score;
            } else if (graded_score >= 40) {
                this.gradedScore = graded_score;
            } else if (graded_score < 40) {
                this.gradedScore = graded_score;
            }
            hasGraded = true;
  
        
        } else {
            System.out.println("Unable to grade assignment.Your experience should be higher then 5 and match the Department");
        }
    }
    //describing display() method to print output
    public void display(){
        super.display();
        System.out.println("Deparment: "+ Department);        
        System.out.println("Years Of Experience: "+ yearsOfExperience);
        System.out.println("Graded Score: "+ gradedScore);
        if(hasGraded){
            System.out.println("Graded Score: "+ gradedScore);
        }
        else {
            System.out.println("Score not graded yet.");
        }
    }

    
}