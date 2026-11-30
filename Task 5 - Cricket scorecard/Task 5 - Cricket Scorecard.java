public class Main {
    public static void main(String[] args) {

        String[] players = {"Virat", "Rohit", "Gill", "Rahul", "Hardik"};
        int[] runs = {45, 78, 22, 56, 88};

        int total = 0;
        int highest = runs[0];
        int highestIndex = 0;

        System.out.println("Cricket Scorecard:");

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " - " + runs[i] + " runs");

            total = total + runs[i];

            if (runs[i] > highest) {
                highest = runs[i];
                highestIndex = i;
            }
        }

        System.out.println("\nHighest Scorer: " + players[highestIndex] + " - " + highest + " runs");

        System.out.println("\nPlayers who scored more than 50:");

        for (int i = 0; i < players.length; i++) {
            if (runs[i] > 50) {
                System.out.println(players[i] + " - " + runs[i] + " runs");
            }
        }
        
        System.out.println("\nTotal Team Score: " + total);
    }
}