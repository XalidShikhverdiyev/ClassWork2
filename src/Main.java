void main() {
    Student student1 = new Student("Ali" , 101 , 75);
    Student student2 = new Student("Sara" , 102 , 45);

    //DisplayInfo of Students
    System.out.println(student1.displayInfo());

    System.out.println("================================");
    
    System.out.println(student2.displayInfo());

    System.out.println("================================");

    // After Update Grade
    System.out.println(student1.updateGrade(60));
    System.out.println(student2.updateGrade(11));

    System.out.println("================================");
    //Passed or Failed
    System.out.println(student1.isPassed());
    System.out.println(student2.isPassed());

    System.out.println("================================");

    //Final result of the assessment
    System.out.println(student1.getGradeLetter());
    System.out.println(student2.getGradeLetter());
}
