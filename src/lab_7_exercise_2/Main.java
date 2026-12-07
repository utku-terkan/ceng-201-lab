/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_2;
public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        // Create five students.
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);
        // Add students to the doubly linked list.
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);
        // Add students to the waiting queue.
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);
        waitingQueue.display();
        System.out.println("\n--- Grading Assignments ---");
        // Grade the first three students.
        Student student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 80);
        System.out.println(student.name + " graded: " + student.grade);
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 95);
        System.out.println(student.name + " graded: " + student.grade);
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 65);
        System.out.println(student.name + " graded: " + student.grade);
        // Display the remaining students.
        waitingQueue.display();
        // Search for Zeynep.
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }
        // Delete Can from the student list.
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
        studentList.displayForward();
        // Sort students by grade.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}
