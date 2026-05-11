/*

Commands to Run - 
javac Berkeley.java
java Berkeley 

*/

import java.io.*;
import java.net.*;
import java.util.*;

public class Berkeley {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("1.Master  2.Slave : ");
        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1)
            master(sc);
        else
            slave(sc);
    }

    // -------- MASTER --------
    static void master(Scanner sc) throws Exception {

        System.out.print("Enter no. of clients: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Master Time (HH:MM:SS): ");
        long mTime = toMillis(sc.nextLine());

        ServerSocket ss = new ServerSocket(5000);
        Socket[] s = new Socket[n];
        ObjectOutputStream[] out = new ObjectOutputStream[n];
        ObjectInputStream[] in = new ObjectInputStream[n];

        System.out.println("Waiting for clients...");

        for (int i = 0; i < n; i++) {
            s[i] = ss.accept();
            out[i] = new ObjectOutputStream(s[i].getOutputStream());
            in[i] = new ObjectInputStream(s[i].getInputStream());
            System.out.println("Client-" + (i + 1) + " connected");
        }

        long[] t = new long[n];

        // Request time
        for (int i = 0; i < n; i++)
            out[i].writeObject("T");

        // Receive time
        for (int i = 0; i < n; i++)
            t[i] = (long) in[i].readObject();

        // ORIGINAL TIMES
        System.out.println("\n--- ORIGINAL TIMES ---");
        System.out.println("Master: " + toTime(mTime));
        for (int i = 0; i < n; i++)
            System.out.println("Client-" + (i + 1) + ": " + toTime(t[i]));

        // Average calculation
        long sum = mTime;
        for (long x : t)
            sum += x;
        long avg = sum / (n + 1);

        System.out.println("\nAverage Time: " + toTime(avg));

        // ADJUSTED TIMES
        System.out.println("\n--- ADJUSTED TIMES ---");

        for (int i = 0; i < n; i++) {
            long adj = avg - t[i];
            out[i].writeObject(adj);
            System.out.println("Client-" + (i + 1) + ": " + toTime(t[i] + adj));
        }

        System.out.println("Master: " + toTime(mTime + (avg - mTime)));

        ss.close();
    }

    // -------- SLAVE --------
    static void slave(Scanner sc) throws Exception {

        Socket s = new Socket("localhost", 5000);
        ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(s.getInputStream());

        System.out.print("Enter Client Time (HH:MM:SS): ");
        long t = toMillis(sc.nextLine());

        Object msg = in.readObject();

        if (msg.equals("T")) {
            out.writeObject(t);

            long adj = (long) in.readObject();
            long newTime = t + adj;

            // IMPORTANT FOR EXAM
            System.out.println("Original Time: " + toTime(t));
            System.out.println("Updated Time:  " + toTime(newTime));
        }

        s.close();
    }

    // -------- TIME FUNCTIONS --------
    static long toMillis(String t) {
        String[] p = t.split(":");
        return (Integer.parseInt(p[0]) * 3600 +
                Integer.parseInt(p[1]) * 60 +
                Integer.parseInt(p[2])) * 1000;
    }

    static String toTime(long ms) {
        long s = ms / 1000;
        return String.format("%02d:%02d:%02d", s / 3600, (s % 3600) / 60, s % 60);
    }
}
