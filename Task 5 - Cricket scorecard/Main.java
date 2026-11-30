public class Main {
    public static void main(String[] args) {

        String[] players = {"Virat", "Rohit", "Gill", "Rahul", "Hardik"};
        int[] runs = {45, 78, 22, 56, 88};

        int total = 0;
        int highest = runs[0];
        int highestIndex = 0;

        // Print player names and runs
        System.out.println("Cricket Scorecard:");

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " - " + runs[i] + " runs");

            // Calculate total team score
            total = total + runs[i];

            // Find highest scorer
            if (runs[i] > highest) {
                highest = runs[i];
                highestIndex = i;
            }
        }

        // Print highest scorer
        System.out.println("\nHighest Scorer: " + players[highestIndex] + " - " + highest + " runs");

        // Find players who scored more than 50
        System.out.println("\nPlayers who scored more than 50:");

        for (int i = 0; i < players.length; i++) {
            if (runs[i] > 50) {
                System.out.println(players[i] + " - " + runs[i] + " runs");
            }
        }

        // Print total team score
        System.out.println("\nTotal Team Score: " + total);
    }
}