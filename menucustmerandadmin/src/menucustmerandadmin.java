import java.util.ArrayList;
import java.util.Scanner;

public class menucustmerandadmin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Priority array
        String[] priorities = {"LOW", "MEDIUM", "HIGH"};

        // Ticket storage
        ArrayList<Integer> ticketNumbers = new ArrayList<>();
        ArrayList<String> descriptions = new ArrayList<>();
        ArrayList<String> ticketPriorities = new ArrayList<>();

        int mainChoice = 0;
        boolean running = true;

        while (running) {

            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Customer Operations");
            System.out.println("2. Admin Operations");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            mainChoice = sc.nextInt();

            // ---------------- CUSTOMER ----------------
            if (mainChoice == 1) {

                System.out.println("\n--- Customer Menu ---");
                System.out.println("1. Create Ticket");
                System.out.println("2. Back");
                System.out.print("Choose: ");
                int custChoice = sc.nextInt();

                if (custChoice == 1) {

                    System.out.print("Enter Ticket Number: ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.println("Choose Priority:");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM (default)");
                    System.out.println("3. HIGH");
                    System.out.print("Choose: ");
                    int pChoice = sc.nextInt();

                    String chosenPriority = "MEDIUM";
                    if (pChoice >= 1 && pChoice <= 3) {
                        chosenPriority = priorities[pChoice - 1];
                    }

                    ticketNumbers.add(num);
                    descriptions.add(desc);
                    ticketPriorities.add(chosenPriority);

                    System.out.println("Ticket created successfully!");
                }

                // ---------------- ADMIN ----------------
            } else if (mainChoice == 2) {

                System.out.print("Enter Admin PIN: ");
                int pin = sc.nextInt();

                if (pin == 1234) {

                    System.out.println("\n--- Admin Menu ---");
                    System.out.println("1. View Ticket");
                    System.out.println("2. Update Ticket");
                    System.out.println("3. Back");
                    System.out.print("Choose: ");
                    int adminChoice = sc.nextInt();

                    if (adminChoice == 1) {

                        System.out.print("Enter Ticket Number: ");
                        int searchNum = sc.nextInt();

                        boolean found = false;

                        for (int i = 0; i < ticketNumbers.size(); i++) {
                            if (ticketNumbers.get(i) == searchNum) {
                                System.out.println("Description: " + descriptions.get(i));
                                System.out.println("Priority: " + ticketPriorities.get(i));
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("Ticket not found.");
                        }

                    } else if (adminChoice == 2) {

                        System.out.print("Enter Ticket Number: ");
                        int searchNum = sc.nextInt();
                        sc.nextLine();

                        boolean found = false;

                        for (int i = 0; i < ticketNumbers.size(); i++) {
                            if (ticketNumbers.get(i) == searchNum) {
                                System.out.print("Enter new description: ");
                                descriptions.set(i, sc.nextLine());
                                System.out.println("Ticket updated successfully!");
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("Ticket not found.");
                        }
                    }

                } else {
                    System.out.println("Invalid PIN!");
                }

                // ---------------- EXIT ----------------
            } else if (mainChoice == 3) {
                System.out.println("Exiting the application. Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
