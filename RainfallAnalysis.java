import java.util.Random;

public class RainfallAnalysis {
    public static void main(String[] args) {
        Random random = new Random();
        int[] rainfall = new int[30];
        int total = 0;
        int wetDays = 0;

        System.out.println("Daily Rainfall Readings:");
        for (int i = 0; i < rainfall.length; i++) {
            rainfall[i] = random.nextInt(61); // 0 to 60 inclusive
            total += rainfall[i];
            if (rainfall[i] > 30) {
                wetDays++;
            }
            System.out.println("Day " + (i + 1) + ": " + rainfall[i] + " mm");
        }

        double average = total / 30.0;

        System.out.println("\nTotal Monthly Rainfall: " + total + " mm");
        System.out.println("Average Daily Rainfall: " + average + " mm");
        System.out.println("Number of Wet Days: " + wetDays);

        if (total <= 300) {
            System.out.println("Classification: Dry");
        } else if (total < 600) {
            System.out.println("Classification: Normal");
        } else {
            System.out.println("Classification: Flood-risk");
        }
    }
}