import java.util.*;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\n1.Add First 2.Add Last 3.Add Pos 4.Del Name 5.Del Pos 6.Search 7.Show 8.Exit: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 8) break;

            switch (ch) {
                case 1 -> {
                    System.out.print("Stop: ");
                    stops.addFirst(sc.nextLine());
                    System.out.println("Added at start.");
                }
                case 2 -> {
                    System.out.print("Stop: ");
                    stops.addLast(sc.nextLine());
                    System.out.println("Added at end.");
                }
                case 3 -> {
                    System.out.print("Stop: ");
                    String s = sc.nextLine();
                    System.out.print("Pos (0-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 0 && pos <= stops.size()) {
                        stops.add(pos, s);
                        System.out.println("Added at " + pos);
                    } else {
                        System.out.println("Invalid position.");
                    }
                }
                case 4 -> {
                    System.out.print("Stop name: ");
                    System.out.println(stops.remove(sc.nextLine()) ? "Removed." : "Not found.");
                }
                case 5 -> {
                    System.out.print("Pos (0-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos >= 0 && pos < stops.size())
                        System.out.println("Removed: " + stops.remove(pos));
                    else
                        System.out.println("Not found.");
                }
                case 6 -> {
                    System.out.print("Search stop: ");
                    int idx = stops.indexOf(sc.nextLine());
                    System.out.println(idx != -1 ? "Found at index " + idx : "Not found.");
                }
                case 7 -> System.out.println("Route: " + stops);
            }
        }
        sc.close();
    }
}
