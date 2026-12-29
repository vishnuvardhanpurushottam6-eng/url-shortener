
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, String> links = new HashMap<>();

        int counter = 1;

        while (true) {

            System.out.println("\n1. Shorten URL");
            System.out.println("2. Retrieve URL");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter original URL: ");
                    String originalURL = sc.nextLine();

                    String shortCode = Base62.encode(counter);

                    links.put(shortCode, originalURL);

                    System.out.println("Short URL: " + shortCode);

                    counter++;
                    break;

                case 2:
                    System.out.print("Enter short code: ");
                    String code = sc.nextLine();

                    if (links.containsKey(code)) {
                        System.out.println("Original URL: " + links.get(code));
                    } else {
                        System.out.println("Short code not found!");
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
