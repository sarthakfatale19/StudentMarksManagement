/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Java program on Constructors
 */


// Employee.java
public class Employee {
    // Instance variables
    private String firstName;
    private String lastName;
    private double monthlySalary;

    // Constructor to initialize variables
    public Employee(String firstName, String lastName, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        if (monthlySalary > 0.0) {
            this.monthlySalary = monthlySalary;
        } else {
            this.monthlySalary = 0.0;
        }
    }

    // Getter and Setter for firstName
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }

    // Getter and Setter for lastName
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLastName() {
        return lastName;
    }

    // Getter and Setter for monthlySalary
    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary > 0.0) {
            this.monthlySalary = monthlySalary;
        }
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Method to calculate yearly salary
    public double getYearlySalary() {
        return monthlySalary * 12;
    }

    // Method to increase salary by a given percentage
    public void raiseSalary(double percent) {
        if (percent > 0) {
            monthlySalary += monthlySalary * percent / 100;
        }
    }
}

// EmployeeTest.java
public class EmployeeTest {
    public static void main(String[] args) {
        // Create two Employee objects
        Employee emp1 = new Employee("Sarthak", "Fatale", 30000.00);
        Employee emp2 = new Employee("Priya", "Sharma", 45000.00);

        // Display yearly salaries before raise
        System.out.println("Yearly Salaries before 10% raise:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() +
                ": ₹" + emp1.getYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() +
                ": ₹" + emp2.getYearlySalary());

        // Give each employee a 10% raise
        emp1.raiseSalary(10);
        emp2.raiseSalary(10);

        // Display yearly salaries after raise
        System.out.println("\nYearly Salaries after 10% raise:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName() +
                ": ₹" + emp1.getYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName() +
                ": ₹" + emp2.getYearlySalary());
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Yearly Salaries before 10% raise:
Sarthak Fatale: ₹360000.0
Priya Sharma: ₹540000.0

Yearly Salaries after 10% raise:
Sarthak Fatale: ₹396000.0
Priya Sharma: ₹594000.0
   
*/