import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteSystem {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        // Pre-populating a few sample stops (optional, can be removed if starting empty)
        route.add("Majestic");
        route.add("Basavanagudi");
        route.add("Jayanagar");

        do {
            System.out.println("\n=== BUS ROUTE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add bus stop at the beginning");
            System.out.println("2. Add bus stop at the end");
            System.out.println("3. Add bus stop at a specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete bus route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name to add at beginning: ");
                    String firstStop = sc.nextLine().trim();
                    route.addFirst(firstStop);
                    System.out.println("SUCCESS: '" + firstStop + "' added at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name to add at end: ");
                    String lastStop = sc.nextLine().trim();
                    route.addLast(lastStop);
                    System.out.println("SUCCESS: '" + lastStop + "' added at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String midStop = sc.nextLine().trim();
                    System.out.print("Enter position (1 to " + (route.size() + 1) + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    if (pos >= 1 && pos <= route.size() + 1) {
                        route.add(pos - 1, midStop);
                        System.out.println("SUCCESS: '" + midStop + "' added at position " + pos + ".");
                    } else {
                        System.out.println("ERROR: Invalid position! Valid range is 1 to " + (route.size() + 1) + ".");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine().trim();
                    if (route.remove(removeName)) {
                        System.out.println("SUCCESS: Bus stop '" + removeName + "' removed from the route.");
                    } else {
                        System.out.println("NOT FOUND: Bus stop '" + removeName + "' does not exist in the route.");
                    }
                    break;

                case 5:
                    if (route.isEmpty()) {
                        System.out.println("Route is empty. Nothing to remove.");
                        break;
                    }
                    System.out.print("Enter position to remove (1 to " + route.size() + "): ");
                    int delPos = sc.nextInt();
                    sc.nextLine();

                    if (delPos >= 1 && delPos <= route.size()) {
                        String removed = route.remove(delPos - 1);
                        System.out.println("SUCCESS: Removed '" + removed + "' from position " + delPos + ".");
                    } else {
                        System.out.println("ERROR: Invalid position! Valid range is 1 to " + route.size() + ".");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine().trim();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("FOUND: '" + searchStop + "' is Stop #" + (index + 1) + " on the route.");
                    } else {
                        System.out.println("NOT FOUND: Bus stop '" + searchStop + "' is not on this route.");
                    }
                    break;

                case 7:
                    System.out.println("\n--- Current Bus Route Sequence ---");
                    if (route.isEmpty()) {
                        System.out.println("No bus stops in the route.");
                    } else {
                        for (int i = 0; i < route.size(); i++) {
                            System.out.print("[" + (i + 1) + ". " + route.get(i) + "]");
                            if (i < route.size() - 1) {
                                System.out.print(" -> ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 8.");
            }
        } while (choice != 8);

        sc.close();
    }
}
