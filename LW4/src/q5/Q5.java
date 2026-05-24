package q5;

public class Q5 {

    static void main(String[] args) {

        Lecturer lecturer1 = new Lecturer();
        lecturer1.setLecturerName("Dr.Perera");
        lecturer1.setCourseTeaching("Object Oriented Programming");

        Course course1 = new Course();
        course1.setCourseName("Object Oriented Programming");
        course1.setCourseCode("CT101");
        course1.setLecturer(lecturer1);

        Student student1 = new Student();
        student1.setStudentName("Nimal");
        student1.setDegreeName("BSc in Computing and Technology");
        student1.setCourseFollowing("Object Oriented Programming");

        System.out.println("Lecturer Name: " + lecturer1.getLecturerName());

        System.out.println("Course Name: " + course1.getCourseName());

        System.out.println("Course Code: " + course1.getCourseCode());

        System.out.println("Student Name: " + student1.getStudentName());

        System.out.println("Degree Name: " + student1.getDegreeName());

        System.out.println("Course Following: " + student1.getCourseFollowing());
    }
}