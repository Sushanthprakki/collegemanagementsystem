package dsProject;
import java.util.Scanner;



class Student {
    int rollNo;
    String name;
    double marks;

    Student(int r, String n, double m) {
        rollNo = r;
        name = n;
        marks = m;
    }
}

class Node {
    String bookName;
    Node next;
    Node(String b) { bookName = b; next = null; }
}

public class CollegeManagementSystem {
    static Student[] students = new Student[100];
    static int studentCount = 0;
    static Node libraryHead = null;
    static String[] stack = new String[10];
    static int top = -1;
    static String[] queue = new String[10];
    static int front = 0, rear = 0;

    static Scanner sc = new Scanner(System.in);

    // Array to store student data
    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int r = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String n = sc.nextLine(); 
        System.out.print("Enter Marks: ");
        double m = sc.nextDouble();
        sc.nextLine(); 
        students[studentCount++] = new Student(r, n, m);
        System.out.println("Student added successfully!");
    }

   // Linear search to search student
    static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int r = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < studentCount; i++) {
            if (students[i].rollNo == r) {
                System.out.println("Found: " + students[i].name + " | Marks: " + students[i].marks);
                return;
            }
        }
        System.out.println("Student not found.");
    }

 // Bubble sort to sort the students marks wise
    static void sortStudents() {
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                if (students[j].marks < students[j+1].marks) {
                    Student temp = students[j];
                    students[j] = students[j+1];
                    students[j+1] = temp;
                }
            }
        }
        System.out.println("Students sorted by marks (Highest First).");
    }

   // Linked list to issue books
    static void issueBook() {
        System.out.print("How many books do you want to issue? ");
        int count = sc.nextInt();
        sc.nextLine(); 

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter name for Book " + i + ": ");
            String b = sc.nextLine(); 
            
            
            Node newNode = new Node(b);
            newNode.next = libraryHead;
            libraryHead = newNode;
        }
        System.out.println(count + " book(s) recorded in history successfully.");
    }

    static void viewLibrary() {
        Node temp = libraryHead;
        if (temp == null) {
            System.out.println("No books issued yet.");
            return;
        }
        System.out.print("Book Issue History: ");
        while (temp != null) {
            System.out.print("[" + temp.bookName + "] -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

   
    static String currentProfileBio = "No bio set."; 
// Stacks to update profie
    static void pushAction() {
        sc.nextLine();
        
        if (top < stack.length - 1) {
            stack[++top] = currentProfileBio;
            System.out.println("[System] Saving '" + currentProfileBio + "' to Undo History...");
        }

        
        System.out.print("Enter your new Profile Bio: ");
        currentProfileBio = sc.nextLine();
        
        System.out.println("Success! Profile updated to: " + currentProfileBio);
    }

    static void popAction() {
        if (top >= 0) {
           
            currentProfileBio = stack[top--];
            System.out.println("Action Undone! Profile restored to: " + currentProfileBio);
        } else {
            System.out.println("Error: No history found. Cannot undo.");
        }
    }

   // queue to add students in line
    static void enqueue() {
        sc.nextLine(); 
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        if (rear < queue.length) {
            queue[rear++] = name;
            System.out.println(name + " added to queue.");
        }
    }

    static void dequeue() {
        if (front < rear) {
            System.out.println("Admitted: " + queue[front++]);
        } else {
            System.out.println("Queue is empty.");
        }
    }

   // MAIN METHOD
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- COLLEGE MANAGEMENT SYSTEM MENU ---");
            System.out.println("1. Add Student(Array)     2. Search Student(Linear search)    3. Sort Students(Bubble sort)");
            System.out.println("4. Issue Book (linked list)    5. View Library(linked list)      6. Update Profile(Stacks)");
            System.out.println("7. Undo Update(Stacks)      8. Join Queue(Queues)        9. Process Admission(Dequeue)");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
          
            
            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: searchStudent(); break;
                case 3: sortStudents(); break;
                case 4: issueBook(); break;
                case 5: viewLibrary(); break;
                case 6: pushAction(); break;
                case 7: popAction(); break;
                case 8: enqueue(); break;
                case 9: dequeue(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
    }
}