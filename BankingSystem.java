package Day4;
import java.util.Scanner;
class Employee {
    String name, designation;
    int age;
    double salary;
    void create(Scanner sc) {
        System.out.print("Enter the name: ");
        name = sc.nextLine();
        System.out.print("Enter the age (18-60): ");
        age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter designation (Programmer/Manager/Tester): ");
        designation = sc.nextLine();
        if (designation.equalsIgnoreCase("Programmer"))
            salary = 20000;
        else if (designation.equalsIgnoreCase("Manager"))
            salary = 25000;
        else
            salary = 15000;
        System.out.println("Employee created successfully!\n");
    }
    void display() {
        System.out.println("----- Employee Details -----");
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Designation : " + designation);
        System.out.println("Salary      : " + salary);
        System.out.println("-----------------------------\n");
    }
    void raiseSalary(Scanner sc) {
        System.out.print("Enter the raise amount: ");
        double amount = Double.parseDouble(sc.nextLine());
        salary += amount;
        System.out.println("Salary raised successfully! New salary: " + salary + "\n");
    }
}
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee emp = new Employee();
        int choice;
        do {
            System.out.println("========= MENU =========");
            System.out.println("1) Create");
            System.out.println("2) Display");
            System.out.println("3) Raise Salary");
            System.out.println("4) Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    emp.create(sc);
                    emp.display();
                    break;
                case 2:
                    emp.display();
                    break;
                case 3:
                    emp.raiseSalary(sc);
                    break;
                case 4:
                    System.out.println("Exiting the application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
        sc.close();
    }
}