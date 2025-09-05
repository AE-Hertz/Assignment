public class Person {
    private String name;
    public Person() { this.name = "Unknown"; }
    public Person(String name) { this.name = name; }
    public String getName() { return name; }
    public String describe() { return "Person: " + name; }
}