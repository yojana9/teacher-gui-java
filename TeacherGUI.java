import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.util.ArrayList;

public class TeacherGUI {
    // Declaring Instance Variable
    private JFrame frame;
    private JPanel panel, buttonPanel;
    // Labels for input fields
    private JLabel registerteacherIdLabel, registerteacherNameLabel, registersalaryLabel,registeraddressLabel,registerworkingTypeLabel, registeremploymentStatusLabel, registerworkingHoursLabel, registerDepartmentLabel, registeryearsOfExperienceLabel, registergradedScoreLabel, registerhasGradedLabel, registerSpecializationLabel, registeracademicQualificationsLabel, registerperfomanceindexLabel, registerisCertifiedLabel;
    private JTextField registerteacherIdTxt, registerteacherNameTxt, registersalaryTxt,registeraddressTxt,registerworkingTypeTxt, registeremploymentStatusTxt, registerworkingHoursTxt, registerDepartmentTxt, registeryearsOfExperienceTxt, registergradedScoreTxt, registerhasGradedTxt, registerSpecializationTxt, registeracademicQualificationsTxt, registerperfomanceindexTxt, registerisCertifiedTxt;
    private JButton lecturerButton, tutorButton, gradetheAssignmentsButton, settheSalaryofTutorButton, removetheTutorButton, displayButton, clearButton;
    private Color colorWHITE;
    public ArrayList<Teacher> teacherList = new ArrayList<>();
     
   
   
    // Declaring Constructor
    public TeacherGUI() {
        colorWHITE=Color.WHITE;
        frame = new JFrame("Teacher GUI");
        frame.setSize(700, 900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Creating panels and layout 
        panel = new JPanel(new GridBagLayout());
        buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.insets = new Insets(10, 10, 10, 10);
        //Creating header panel
        JPanel headerPanel = new JPanel(new GridLayout(1, 1));
        JLabel heading = new JLabel("Teacher Record");
        heading.setForeground(Color.PINK);
        headerPanel.setBackground(colorWHITE); 
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(heading);

        GridBagConstraints headerConstraints = new GridBagConstraints();
        headerConstraints.gridx = 0;
        headerConstraints.gridy = 0;
        headerConstraints.gridwidth = 10;     
        panel.add(headerPanel, headerConstraints);
        
        //Adding labels and text fields
        registerteacherIdLabel = new JLabel("Teacher Id");
        registerteacherIdTxt = new JTextField(20);

        registerteacherNameLabel = new JLabel("Teacher Name");
        registerteacherNameTxt = new JTextField(15);

        registerworkingTypeLabel = new JLabel("Working Type");
        registerworkingTypeTxt = new JTextField(15);

        registeremploymentStatusLabel = new JLabel("Employment Status");
        registeremploymentStatusTxt = new JTextField(15);

        registerworkingHoursLabel = new JLabel("Working Hours");
        registerworkingHoursTxt = new JTextField(15);

        registerDepartmentLabel = new JLabel("Department");
        registerDepartmentTxt = new JTextField(15);

        registeryearsOfExperienceLabel = new JLabel("Years Of Experience");
        registeryearsOfExperienceTxt = new JTextField(15);
         
        registeraddressLabel = new JLabel("Address");
        registeraddressTxt = new JTextField(15);

        registergradedScoreLabel = new JLabel("Graded Score");
        registergradedScoreTxt = new JTextField(15);

        registerhasGradedLabel = new JLabel("Has Graded");
        registerhasGradedTxt = new JTextField(15);

        registerSpecializationLabel = new JLabel("Specialization");
        registerSpecializationTxt = new JTextField(15);

        registeracademicQualificationsLabel = new JLabel("Academic Qualifications");
        registeracademicQualificationsTxt = new JTextField(15);

        registerperfomanceindexLabel = new JLabel("Perfomance Index");
        registerperfomanceindexTxt = new JTextField(15);
        
        registersalaryLabel = new JLabel("Salary");
        registersalaryTxt = new JTextField(15);

        registerisCertifiedLabel = new JLabel("Is Certified");
        registerisCertifiedTxt = new JTextField(15);
        //Placing buttons and defining their functions
        lecturerButton = new JButton("Lecturer");
        lecturerButton.setPreferredSize(new Dimension(120,60));
        tutorButton = new JButton("Tutor");
        tutorButton.setPreferredSize(new Dimension(120,60));
        gradetheAssignmentsButton = new JButton("Grade Assignment");
        gradetheAssignmentsButton.setPreferredSize(new Dimension(120,60));
        settheSalaryofTutorButton = new JButton("Set Salary of Tutor");
        settheSalaryofTutorButton.setPreferredSize(new Dimension(120,60));
        removetheTutorButton = new JButton("Remove Tutor");
        removetheTutorButton .setPreferredSize(new Dimension(120,60));
        displayButton = new JButton("Display");
        displayButton.setPreferredSize(new Dimension(120,60));
        clearButton = new JButton("Clear");
        clearButton.setPreferredSize(new Dimension(120,60));
       
       
       

        lecturerButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        System.out.println("Lecturer button clicked"); // Adding this line to check if the button is being triggered.
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            String teacherName = registerteacherNameTxt.getText();
            String address  = registeraddressTxt.getText();
            String workingType = registerworkingTypeTxt.getText();
            String employmentStatus  = registeremploymentStatusTxt.getText();
            String gradedScore  = registergradedScoreTxt.getText();
            int yearsOfExperience  = Integer.parseInt(registeryearsOfExperienceTxt.getText());
            // Assuming Lecturer constructor doesn't throw exceptions not caught here
            Lecturer lecturer = new Lecturer(teacherId, teacherName, address, workingType, employmentStatus,null, yearsOfExperience);
            teacherList.add(lecturer);
            JOptionPane.showMessageDialog(frame, "Lecturer added");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for teacher Id or years of experience. Please enter valid numbers.");
        } catch (Exception ex) {
            ex.printStackTrace(); // Catch-all to diagnose other unexpected exceptions.
            JOptionPane.showMessageDialog(frame, "An error occurred: " + ex.getMessage());
        }
    }
});

           

    tutorButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            String teacherName = registerteacherNameTxt.getText();
            String address  = registeraddressTxt.getText();
            String workingType = registerworkingTypeTxt.getText();
            String employmentStatus  = registeremploymentStatusTxt.getText();
            int workingHours = Integer.parseInt(registerworkingHoursTxt.getText());
            double salary  = Double.parseDouble(registersalaryTxt.getText());
            String specialization  = registerSpecializationTxt.getText();
            String academicQualifications = registeracademicQualificationsTxt.getText();
            int performanceIndex = Integer.parseInt(registerperfomanceindexTxt.getText());
            Tutor tutor = new Tutor(teacherId, teacherName, address, workingType, employmentStatus,workingHours,salary,specialization,academicQualifications,performanceIndex);
            teacherList.add(tutor);
            JOptionPane.showMessageDialog(frame, "Tutor added");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for teacher Id, working hours, or performance index. Please enter valid numbers.");
        }
    }
});

               
   

                gradetheAssignmentsButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            int gradedScore = Integer.parseInt(registergradedScoreTxt.getText());
            int yearsOfExperience = Integer.parseInt(registeryearsOfExperienceTxt.getText());
            String department = registerDepartmentTxt.getText();
            JOptionPane.showMessageDialog(frame, "Grade the Assignments added");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});


   
                settheSalaryofTutorButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            double newSalary = Double.parseDouble(registersalaryTxt.getText());
            int newPerformanceIndex = Integer.parseInt(registerperfomanceindexTxt.getText());
            JOptionPane.showMessageDialog(frame, "Salary of tutor updated successfully");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for teacher Id, new salary, or new performance index. Please enter valid numbers.");
        }
    }
});


                removetheTutorButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            JOptionPane.showMessageDialog(frame, "Tutor removed successfully");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for teacher Id. Please enter a valid number.");
        }
    }
});

       

       
            displayButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            int teacherId = Integer.parseInt(registerteacherIdTxt.getText());
            JOptionPane.showMessageDialog(frame, "Displaying tutor information for ID: " + teacherId);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for teacher Id. Please enter a valid number.");
        }
    }
});

       
                clearButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            registerteacherIdTxt.setText("");
            registerteacherNameTxt.setText("");
            registeraddressTxt.setText("");
            registerworkingTypeTxt.setText("");
            registeremploymentStatusTxt.setText("");
            registerworkingHoursTxt.setText("");
            registerDepartmentTxt.setText("");
            registeryearsOfExperienceTxt.setText("");
            registergradedScoreTxt.setText("");
            registerhasGradedTxt.setText("");
            registerSpecializationTxt.setText("");
            registeracademicQualificationsTxt.setText("");
            registerperfomanceindexTxt.setText("");
            registerisCertifiedTxt.setText("");
            JOptionPane.showMessageDialog(frame, "Text fields cleared");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "An error occurred while clearing the text fields.");
        }
    }
});

        //Grid coordinates determine the position
        constraints.gridx = 2;
        constraints.gridy = 2;
        panel.add(registerteacherIdLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerteacherIdTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 3;
        panel.add(registerteacherNameLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerteacherNameTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 4;
        panel.add(registerworkingTypeLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerworkingTypeTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 5;
        panel.add(registeremploymentStatusLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registeremploymentStatusTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 6;
        panel.add(registerworkingHoursLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerworkingHoursTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 7;
        panel.add(registerDepartmentLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerDepartmentTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 8;
        panel.add(registeryearsOfExperienceLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registeryearsOfExperienceTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 9;
        panel.add(registergradedScoreLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registergradedScoreTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 10;
        panel.add(registeraddressLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registeraddressTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 11;
        panel.add(registerSpecializationLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerSpecializationTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 12;
        panel.add(registeracademicQualificationsLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registeracademicQualificationsTxt, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 13;
        panel.add(registerperfomanceindexLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registerperfomanceindexTxt, constraints);
       
        
        constraints.gridx = 2;
        constraints.gridy = 14;
        panel.add(registersalaryLabel, constraints);
       
        constraints.gridx = 3;
        panel.add(registersalaryTxt, constraints);
        
        constraints.gridx = 0;
        constraints.gridy = 15;
        panel.add(lecturerButton, constraints);
       
        constraints.gridx = 1;
        constraints.gridy = 15;
        panel.add(tutorButton, constraints);
       
        constraints.gridx = 2;
        constraints.gridy = 15;
        panel.add(gradetheAssignmentsButton, constraints);
       
    
        constraints.gridx = 3;
        constraints.gridy = 15;
        panel.add(settheSalaryofTutorButton, constraints);
       
        constraints.gridx = 4;
        constraints.gridy = 15;
        panel.add(removetheTutorButton, constraints);
       
        constraints.gridx = 5;
        constraints.gridy = 15;
        panel.add(displayButton, constraints);
       
        constraints.gridx = 6;
        constraints.gridy = 15;
        panel.add(clearButton, constraints);
       
       
        constraints.gridx = 0;
        constraints.gridy = 2;
        constraints.gridwidth = 2;//gridwidth determines the width of each component.
       
       //Adding panel and making frame visible
        frame.getContentPane().add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
            }
         
            public static void main(String[] args) {
                new TeacherGUI();
            }
}
