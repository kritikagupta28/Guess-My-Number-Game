import java.util.Scanner;

public class SongPrinter {
    public static void main(String[] args) throws InterruptedException {
        // Song lyrics and their specific delays
        String[] lines = {
            "So I'ma love you every night like it's the last night",
            "Like it's the last night",
            "If the world was ending",
            "I'd wanna be next to you",
            "If the party was over and our time on Earth was through",
            "I'd wanna hold you just for a while",
            "And die with a smile",
            "If the world was ending",
            "I'd wanna be next to you",
            "Right next to you"
        };

        double[] delays = {0.6, 0.7, 1.0, 4.6, 1.0, 3.6, 1.7, 2.0, 0.9, 1.5};
        Scanner scanner = new Scanner(System.in);
        char targetChar = scanner.next().charAt(0);
        scanner.close();


        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            double delay = delays[i];
            printWithCharDelay(line, targetChar, delay);
            System.out.println();
        }
    }


    private static void printWithCharDelay(String line, char targetChar, double delay) throws InterruptedException {
        for (char c : line.toCharArray()) {
            System.out.print(c);
            Thread.sleep((long) (delay * 1000)); 
        }
        if (line.endsWith(String.valueOf(targetChar))) {
            System.out.println("\nThis line ends with '" + targetChar + "'");
 }
}
}
