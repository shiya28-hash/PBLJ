import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainChoice;
        do {
            System.out.println("\n--- 23BCS11395 PBLJ Exp 2.2 ---");
            System.out.println("1. Part (a) Sum using Autoboxing/Unboxing");
            System.out.println("2. Part (b) Serialization/Deserialization of Student");
            System.out.println("3. Part (c) Employee Management System");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            mainChoice = sc.nextInt();

            switch (mainChoice) {
                case 1:
                    partA(sc);
                    break;
                case 2:
                    partB();
                    break;
                case 3:
                    partC(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (mainChoice != 4);
        sc.close();
    }

    // Part (a)
    private static void partA(Scanner sc) {
        System.out.print("Enter 5 integers: ");
        Integer sum = 0;
        for (int i = 0; i < 5; i++) {
            int num = sc.nextInt();
            sum += num;
        }
        System.out.println("Sum of Integers = " + sum);
    }

    // Part (b)
    private static void partB() {
        String filename = "student.ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            Student s1 = new Student(101, "Somraj", 89.5);
            oos.writeObject(s1);
            System.out.println("Student object serialized.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Student s2 = (Student) ois.readObject();
            System.out.println("Student object deserialized:");
            s2.display();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Part (c)
    private static void partC(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    searchEmployee(sc);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    private static void addEmployee(Scanner sc) {
        try (FileWriter fw = new FileWriter("employees.txt", true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            Employee emp = new Employee(id, name, salary);
            bw.write(emp.toString());
            bw.newLine();
            System.out.println("Employee added successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void viewEmployees() {
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            System.out.println("\n--- Employee Records ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No employees found!");
        }
    }

    private static void searchEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to search: ");
        int searchId = sc.nextInt();
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                if (id == searchId) {
                    System.out.println("Employee Found: " + line);
                    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (!found) {
            System.out.println("Employee not found.");
        }
    }
}

class Student implements Serializable {
    private int id;
    private String name;
    private double marks;
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

class Employee {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public String toString() {
        return id + "," + name + "," + salary;
    }
}
