import java.util.Scanner;
class Person {
    String name;
}
class Student extends Person {
    private String usn;
    private String email;
    private String phone;
    private int marks;
    void setStudent(String name, String usn, String email, String phone, int marks) {
        this.name = name;
        this.usn = usn;
        this.email = email;
        this.phone = phone;
        this.marks = marks;
    }
    String getUsn() {
        return usn;
    }
    String getEmail() {
        return email;
    }
    String getPhone() {
        return phone;
    }
    int getMarks() {
        return marks;
    }
}
public class StudentManagement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] s = new Student[5];
        int count = 0;
        int ch = 0;
        while (ch != 5) {
            System.out.println("\n1.Insert 2.Delete 3.Replace 4.Display 5.Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    if (count < s.length) {
                        s[count] = new Student();
                        String name;
                        do {
                            System.out.print("Enter Name: ");
                            name = sc.nextLine();
                        } while (name.trim().isEmpty());
                        String usn;
                        do {
                            System.out.print("Enter USN: ");
                            usn = sc.nextLine();
                        } while (usn.trim().isEmpty());
                        String email;
                        do {
                            System.out.print("Enter Email: ");
                            email = sc.nextLine();
                        } while (email.trim().isEmpty());
                        String phone;
                        do {
                            System.out.print("Enter Phone: ");
                            phone = sc.nextLine();
                        } while (phone.trim().isEmpty());
                        int marks;
                        do {
                            System.out.print("Enter Marks: ");
                            marks = sc.nextInt();
                        } while (marks <= 0);
                        sc.nextLine();
                        s[count].setStudent(name, usn, email, phone, marks);
                        count++;
                    } else {
                        System.out.println("Student list full");
                    }
                    break;
                case 2:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    if (pos > 0 && pos <= count) {
                        for (int i = pos - 1; i < count - 1; i++) {
                            s[i] = s[i + 1];
                        }
                        count--;
                        System.out.println("Student deleted");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    int r = sc.nextInt();
                    sc.nextLine();
                    if (r > 0 && r <= count) {
                        String name;
                        do {
                            System.out.print("Enter Name: ");
                            name = sc.nextLine();
                        } while (name.trim().isEmpty());
                        String usn;
                        do {
                            System.out.print("Enter USN: ");
                            usn = sc.nextLine();
                        } while (usn.trim().isEmpty());
                        String email;
                        do {
                            System.out.print("Enter Email: ");
                            email = sc.nextLine();
                        } while (email.trim().isEmpty());
                        String phone;
                        do {
                            System.out.print("Enter Phone: ");
                            phone = sc.nextLine();
                        } while (phone.trim().isEmpty());
                        int marks;
                        do {
                            System.out.print("Enter Marks: ");
                            marks = sc.nextInt();
                        } while (marks <= 0);
                        sc.nextLine();
                        s[r - 1].setStudent(name, usn, email, phone, marks);
                        System.out.println("Student replaced");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("No students to display");
                        break;
                    }
                    System.out.println("----------------------------------------------------------------------------");
                    System.out.printf("%-15s %-10s %-20s %-15s %-5s\n", "Name", "USN", "Email", "Phone", "Marks");
                    System.out.println("----------------------------------------------------------------------------");
                    for (int i = 0; i < count; i++) {
                        System.out.printf("%-15s %-10s %-20s %-15s %-5d\n",
                                s[i].name,
                                s[i].getUsn(),
                                s[i].getEmail(),
                                s[i].getPhone(),
                                s[i].getMarks());
                    }
                    System.out.println("----------------------------------------------------------------------------");
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}