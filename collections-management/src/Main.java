import java.util.*;

public class Main {
    private static final List<String> list = new ArrayList<>();
    private static final Set<String> set = new HashSet<>();
    private static final Map<String,Integer> map = new LinkedHashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Lists");
            System.out.println("2. Sets");
            System.out.println("3. Maps");
            System.out.println("4. Exit");
            String c = sc.nextLine().trim();
            if (c.equals("1")) listMenu(sc);
            else if (c.equals("2")) setMenu(sc);
            else if (c.equals("3")) mapMenu(sc);
            else if (c.equals("4")) break;
            else System.out.println("Invalid");
        }
        sc.close();
    }

    private static void listMenu(Scanner sc) {
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Back");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                System.out.println("Enter value:");
                list.add(sc.nextLine());
            } else if (c.equals("2")) {
                System.out.println("Enter value:");
                String v = sc.nextLine();
                if (!list.remove(v)) System.out.println("Not found");
            } else if (c.equals("3")) {
                System.out.println(list);
            } else if (c.equals("4")) return;
            else System.out.println("Invalid");
        }
    }

    private static void setMenu(Scanner sc) {
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Back");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                System.out.println("Enter value:");
                boolean added = set.add(sc.nextLine());
                if (!added) System.out.println("Duplicate");
            } else if (c.equals("2")) {
                System.out.println("Enter value:");
                String v = sc.nextLine();
                if (!set.remove(v)) System.out.println("Not found");
            } else if (c.equals("3")) {
                System.out.println(set);
            } else if (c.equals("4")) return;
            else System.out.println("Invalid");
        }
    }

    private static void mapMenu(Scanner sc) {
        while (true) {
            System.out.println("1. Put");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Back");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                System.out.println("Enter key:");
                String k = sc.nextLine();
                System.out.println("Enter integer value:");
                try {
                    int v = Integer.parseInt(sc.nextLine());
                    if (map.containsKey(k)) System.out.println("Duplicate key");
                    map.put(k,v);
                } catch (Exception ex) {
                    System.out.println("Invalid number");
                }
            } else if (c.equals("2")) {
                System.out.println("Enter key:");
                String k = sc.nextLine();
                if (map.remove(k)==null) System.out.println("Not found");
            } else if (c.equals("3")) {
                System.out.println(map);
            } else if (c.equals("4")) return;
            else System.out.println("Invalid");
        }
    }
}