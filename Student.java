public class Student {
    private static int nextId = 0;
    private String firstName;
    private int id; 
    private String lastName;
    private int gradYear;
    private Course course1;
    private Course course2;
    private Course course3;
    private Course course4;
    private Course course5;

    public Student(String firstName, String lastName, int gradYear, Course course1, Course course2, Course course3, Course course4, Course course5){
        this.id = nextId;
        nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gradYear = gradYear;
        this.course1 = course1;
        this.course2 = course2;
        this.course3 = course3;
        this.course4 = course4;
        this.course5 = course5;
    }

    public boolean isEnrolledIn(Course course){
        return course1 == course
        || course2 == course
        || course3 == course
        || course4 == course
        || course5 == course;
    }

    public static boolean takesSubject(Student student, String subject){
        return student.course1.getSubject().equals(subject) 
        || student.course2.getSubject().equals(subject)
        || student.course3.getSubject().equals(subject)
        || student.course4.getSubject().equals(subject)
        || student.course5.getSubject().equals(subject);
    }

    public String toString(){
        String result = id + " - " + firstName + " " + lastName + " (Class of " + gradYear + ")\n";
        //https://www.google.com/search?q=newline+escape+in+java&oq=newline+escape+in+java&gs_lcrp=EgZjaHJvbWUyBggAEEUYOTIICAEQABgWGB4yCAgCEAAYFhgeMggIAxAAGBYYHjIICAQQABgWGB4yCAgFEAAYFhgeMggIBhAAGBYYHjIICAcQABgWGB4yCAgIEAAYFhgeMgcICRAAGO8F0gEIMzAzM2owajeoAgCwAgA&sourceid=chrome&source=chrome.ob&ie=UTF-8&safe=active&ssui=on
        result += "1. " + course1 + "\n";
        result += "2. " + course2 + "\n";
        result += "3. " + course3 + "\n";
        result += "4. " + course4 + "\n";
        result += "5. " + course5 + "\n";
        return result;
    }
}
