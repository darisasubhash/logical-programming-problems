import java.util.Scanner;

public class Stopwatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press ENTER to start the stopwatch");
        scanner.nextLine();
        long startTime = System.currentTimeMillis();
        System.out.println("Stopwatch started...");
        System.out.println("Press ENTER to stop the stopwatch");
        scanner.nextLine();
        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;
        System.out.println("Elapsed Time: " + (elapsedTime / 1000.0) + " seconds");
    }
}
