/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_2;
class Student {
    int studentId;
    String name;
    int grade;
    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }
    // Return student information.
    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
