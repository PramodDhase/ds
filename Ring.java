/*

Commands to Run - 
javac Ring.java
java Ring 

*/

import java.util.*;

public class Ring {

    static int n = 8;
    static boolean[] active = { true, true, true, true, true, true, true, true };
    static int coordinator = 7;

    public static void election(int initiator) {
        System.out.println("\nProcess " + initiator + " starts election");

        List<Integer> list = new ArrayList<>();
        int i = initiator;

        // Traverse ring
        do {
            if (active[i]) {
                System.out.println("Process " + i + " passes ELECTION message");
                list.add(i);
            }
            i = (i + 1) % n;
        } while (i != initiator);

        // Find highest ID
        int max = Collections.max(list);
        coordinator = max;

        // Announce coordinator
        System.out.println("\nProcess " + coordinator + " becomes COORDINATOR");

        i = coordinator;
        do {
            if (active[i]) {
                System.out.println("Process " + i + " passes COORDINATOR message");
            }
            i = (i + 1) % n;
        } while (i != coordinator);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Current Coordinator (Leader): Process " + coordinator);

        while (true) {
            System.out.println("\n1. Dead Process (Simulate Failure)");
            System.out.println("2. Initiate Election");
            System.out.println("3. Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter process to mark DEAD (0-7): ");
                    int d = sc.nextInt();
                    active[d] = false;
                    System.out.println("Process " + d + " is DEAD");

                    if (d == coordinator) {
                        System.out.println("Coordinator failed!");
                    }
                    break;

                case 2:
                    System.out.print("Enter initiator process (0-7): ");
                    int init = sc.nextInt();
                    election(init);
                    System.out.println("\nNew Coordinator: Process " + coordinator);
                    break;

                case 3:
                    return;
            }
        }
    }
}
