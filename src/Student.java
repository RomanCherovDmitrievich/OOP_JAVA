public class Student implements Comparable<Student> {
    private String firstName;
    private String lastName;
    private int studentId;
    private String email;
    private int mark;
    
    public Student(String firstName, String lastName, int studentId, String email, int mark) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
        this.email = email;
        this.mark = mark;
    }
    
    public String getFirstName() {return firstName;}
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {this.lastName = lastName; }
    
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public int getMark() { return mark; }
    public void setMark(int mark) { this.mark = mark;}

    public String toString() {
        return "Student Details: " + firstName + " " + lastName + ", ID: " + studentId + ", Email: " + email + ", Mark: " + mark;
    }
    
    @Override
    public int compareTo(Student stud2) {
        if((Integer.valueOf(mark).compareTo(Integer.valueOf(stud2.getMark())) < 0 )) return -1;
        if((Integer.valueOf(mark).compareTo(Integer.valueOf(stud2.getMark())) == 0 )) return 0;
        return 1;
    }
}
