import java.util.LinkedList;
import java.util.Scanner;

public class BusManagementSystemMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> route = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n--- BUS ROUTE MANAGEMENT SYSTEM ---");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at specified position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a stop");
            System.out.println("7. Display bus route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter stop name: ");
                    String first = sc.nextLine();
                    route.addFirst(first);
                    System.out.println("Stop added at beginning.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    String last = sc.nextLine();
                    route.addLast(last);
                    System.out.println("Stop added at end.");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    if (pos >= 1 && pos <= route.size() + 1) {
                        route.add(pos - 1, stop);
                        System.out.println("Stop added successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String name = sc.nextLine();

                    if (route.remove(name))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    int removePos = sc.nextInt();

                    if (removePos >= 1 && removePos <= route.size()) {
                        route.remove(removePos - 1);
                        System.out.println("Stop removed successfully.");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    String search = sc.nextLine();

                    if (route.contains(search))
                        System.out.println("Stop found at position: "
                                + (route.indexOf(search) + 1));
                    else
                        System.out.println("Stop not found.");
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("No bus stops available.");
                    } else {
                        System.out.println("Bus Route:");
                        for (String s : route) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);

        sc.close();
    }
}
