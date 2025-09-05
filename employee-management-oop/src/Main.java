import java.util.*;

public class Main {
    public static void main(String[] args) {
        Store s = new Store();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. Update");
            System.out.println("3. Delete");
            System.out.println("4. Display");
            System.out.println("5. Search");
            System.out.println("6. Exit");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                try {
                    System.out.println("Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Name:");
                    String name = sc.nextLine();
                    System.out.println("Department:");
                    String dept = sc.nextLine();
                    System.out.println("Salary:");
                    double sal = Double.parseDouble(sc.nextLine());
                    if (s.find(id)!=null) System.out.println("Duplicate id");
                    else s.add(new Employee(id,name,dept,sal));
                } catch (Exception ex) { System.out.println("Invalid input"); }
            } else if (c.equals("2")) {
                try {
                    System.out.println("Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Name:");
                    String name = sc.nextLine();
                    System.out.println("Department:");
                    String dept = sc.nextLine();
                    System.out.println("Salary:");
                    double sal = Double.parseDouble(sc.nextLine());
                    if (!s.update(id,name,dept,sal)) System.out.println("Not found");
                } catch (Exception ex) { System.out.println("Invalid input"); }
            } else if (c.equals("3")) {
                try {
                    System.out.println("Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    if (!s.delete(id)) System.out.println("Not found");
                } catch (Exception ex) { System.out.println("Invalid input"); }
            } else if (c.equals("4")) {
                for (Employee e : s.all()) System.out.println(e);
            } else if (c.equals("5")) {
                try {
                    System.out.println("Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee e = s.find(id);
                    System.out.println(e==null ? "Not found" : e.toString());
                } catch (Exception ex) { System.out.println("Invalid input"); }
            } else if (c.equals("6")) break;
            else System.out.println("Invalid");
        }
        sc.close();
    }
}