public class Employee extends Person implements Payable {
    private double salary;
    public Employee(String name, double salary) {
        super(name);
        this.salary = salary;
    }
    @Override
    public String describe() { return "Employee: " + getName() + ", " + salary; }
    public double pay() { return salary; }
}