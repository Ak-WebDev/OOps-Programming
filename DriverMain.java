import java.util.Scanner;
import java.text.DecimalFormat;

interface Taxable {
    // tax rates as percentages
    double salesTax = 7.0;    // 7%
    double incomeTax = 10.5;  // 10.5%

    // calculate tax (returns tax amount in currency)
    double calcTax();
}

class Employee implements Taxable {
    private int empId;
    private String name;
    private double yearlySalary;

    public Employee(int empId, String name, double yearlySalary) {
        this.empId = empId;
        this.name = name;
        this.yearlySalary = yearlySalary;
    }

    @Override
    public double calcTax() {
        // incomeTax is stored as percentage (10.5) so divide by 100
        return (incomeTax / 100.0) * yearlySalary;
    }

    // getters (optional)
    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public double getYearlySalary() { return yearlySalary; }
}

class Product implements Taxable {
    private int pid;
    private double price;   // unit price
    private int quantity;

    public Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public double calcTax() {
        // salesTax is percentage (7) -> divide by 100 to compute on unit price
        return (salesTax / 100.0) * price;
    }

    // helper to compute total sales tax for all units (optional)
    public double calcTotalSalesTaxForQuantity() {
        return calcTax() * quantity;
    }

    public int getPid() { return pid; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##");

        System.out.println("Enter Employee details:");
        System.out.print("Employee ID (int): ");
        int empId = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Employee Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Yearly Salary (number): ");
        double yearlySalary = Double.parseDouble(sc.nextLine().trim());

        Employee emp = new Employee(empId, name, yearlySalary);
        double incomeTaxAmount = emp.calcTax();

        System.out.println("\nEnter Product details:");
        System.out.print("Product ID (int): ");
        int pid = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Unit Price (number): ");
        double price = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Quantity (int): ");
        int quantity = Integer.parseInt(sc.nextLine().trim());

        Product prod = new Product(pid, price, quantity);
        double salesTaxPerUnit = prod.calcTax();
        double totalSalesTax = prod.calcTotalSalesTaxForQuantity();

        System.out.println("\n--- Results ---");
        System.out.println("Employee: " + emp.getName() + " (ID: " + emp.getEmpId() + ")");
        System.out.println("Yearly Salary: " + df.format(emp.getYearlySalary()));
        System.out.println("Income Tax (" + Taxable.incomeTax + "%): " + df.format(incomeTaxAmount));

        System.out.println("\nProduct ID: " + prod.getPid());
        System.out.println("Unit Price: " + df.format(prod.getPrice()));
        System.out.println("Sales Tax per unit (" + Taxable.salesTax + "%): " + df.format(salesTaxPerUnit));
        System.out.println("Sales Tax for " + prod.getQuantity() + " units: " + df.format(totalSalesTax));

        sc.close();
    }
}
