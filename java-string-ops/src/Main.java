import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Extract Substring");
            System.out.println("2. Split Sentence");
            System.out.println("3. Exit");
            String choice = sc.nextLine().trim();
            if (choice.equals("1")) {
                System.out.println("Enter text:");
                String text = sc.nextLine();
                System.out.println("Enter start index:");
                String s = sc.nextLine();
                System.out.println("Enter end index:");
                String e = sc.nextLine();
                try {
                    int start = Integer.parseInt(s);
                    int end = Integer.parseInt(e);
                    if (start < 0 || end > text.length() || start > end) {
                        System.out.println("Invalid index");
                    } else {
                        System.out.println(text.substring(start, end));
                    }
                } catch (Exception ex) {
                    System.out.println("Invalid input");
                }
            } else if (choice.equals("2")) {
                System.out.println("Enter sentence:");
                String sentence = sc.nextLine();
                String[] words = sentence.trim().split("\s+");
                for (String w : words) System.out.println(w);
            } else if (choice.equals("3")) {
                break;
            } else {
                System.out.println("Invalid option");
            }
        }
        sc.close();
    }
}