public class Main {
    public static void main(String[] args) {
        Person p = new Person("Alex");
        System.out.println(p.describe());
        Employee e = new Employee("Jordan", 50000);
        System.out.println(e.describe());
        System.out.println("Pay: " + e.pay());
        Calculator c = new Calculator();
        System.out.println("Add ints: " + c.add(2,3));
        System.out.println("Add doubles: " + c.add(2.5,3.5));
        System.out.println("Add triple: " + c.add(1.0,2.0,3.0));
        Animal a = new Dog();
        System.out.println(a.speak());
    }
}