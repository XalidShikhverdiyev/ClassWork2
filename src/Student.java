public class Student {
    private String name;
    private int studentId;
    private double grade;

    public Student(String name, int studentId, double grade) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String displayInfo(){
        return "Student Name: " + getName() + "\n" +
                "Student ID: " + getStudentId() + "\n"+
                "Grade: " + getGrade();
    }

    public String updateGrade(double newGrade){
        setGrade(newGrade);
        return "Upgraded Grade Of " + getName() + " is: " + getGrade();
    }

    public String isPassed(){
        if(getGrade() >= 60){
            return getName() + " Passed";
        } else {
            return getName() + " Failed";
        }
    }

    public String getGradeLetter(){
        String letter;
        if (getGrade() >= 90)      letter = "A";
        else if (getGrade() >= 80) letter = "B";
        else if (getGrade() >= 70) letter = "C";
        else if (getGrade() >= 60) letter = "D";
        else                       letter = "F";

        return getName() + " " + letter;
    }

}
