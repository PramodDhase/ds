/*

Commands to Run - 
javac Bully.java
java Bully 

*/

import java.util.*;

public class Bully {

    static int n = 8;
    static boolean[] active = { true, true, true, true, true, true, true, true };
    static int coordinator = 7;

    public static void election(int p) {
        System.out.println("\nProcess " + p + " starts election");

        boolean found = false;

        // Send ELECTION to higher processes
        for (int i = p + 1; i < n; i++) {
            if (active[i]) {
                System.out.println("Process " + p + " sends ELECTION to " + i);
                found = true;
            }
        }

        // If no higher process → becomes coordinator
        if (!found) {
            coordinator = p;
            System.out.println("Process " + p + " becomes COORDINATOR");
            return;
        }

        // All higher processes send OK
        for (int i = p + 1; i < n; i++) {
            if (active[i]) {
                System.out.println("Process " + i + " sends OK to " + p);
            }
        }

        // Next higher process continues election
        for (int i = p + 1; i < n; i++) {
            if (active[i]) {
                election(i);
                return;
            }
        }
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
