/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_2;
public class StudentDoublyList {
    class Node {
        Student data;
        Node next;
        Node prev;
        Node(Student data) {
            this.data = data;
        }
    }
    Node head;
    Node tail;
    // Insert a student at the end of the list.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    // Search for a student by ID.
    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    // Update the grade of a student.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student != null) {
            student.grade = newGrade;
            return true;
        }
        return false;
    }
    // Delete a student from the list.
    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                // Update the previous connection.
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }
                // Update the next connection.
                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }
    // Display students from head to tail.
    public void displayForward() {
        Node current = head;
        System.out.println("\nStudent Records (Forward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    // Display students from tail to head.
    public void displayBackward() {
        Node current = tail;
        System.out.println("\nStudent Records (Backward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }
    // Sort students using Selection Sort.
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node min = current;
            Node temp = current.next;
            // Find the student with the lowest grade.
            while (temp != null) {
                if (temp.data.grade < min.data.grade) {
                    min = temp;
                }
                temp = temp.next;
            }
            // Swap student data.
            Student student = current.data;
            current.data = min.data;
            min.data = student;
            current = current.next;
        }
    }
    // Sort students using Insertion Sort.
    public void insertionSort() {
        if (head == null) {
            return;
        }
        Node current = head.next;
        while (current != null) {
            Student key = current.data;
            Node previous = current.prev;
            // Move students with higher grades forward.
            while (previous != null &&
                    previous.data.grade > key.grade) {
                previous.next.data = previous.data;
                previous = previous.prev;
            }
            // Insert the student in the correct position.
            if (previous == null) {
                head.data = key;
            } else {
                previous.next.data = key;
            }
            current = current.next;
        }
    }
}