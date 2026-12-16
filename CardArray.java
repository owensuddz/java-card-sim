import java.util.Random;

public class CardArray {

    public static void main(String[] args) {
        partOne();
        System.out.println();
        partTwo();
    }

    public static void partOne() {
        Random rand = new Random();
        int[] hand = new int[5];
        int fourOfAKindCount = 0;

        for (int deal = 0; deal < 8000; deal++) {

            // deal 5 cards
            for (int i = 0; i < hand.length; i++) {
                hand[i] = rand.nextInt(13) + 1;
            }

            // print hand
            for (int i = 0; i < hand.length; i++) {
                System.out.print(hand[i]);
            }
            System.out.println();

            // count occurrences of each rank
            int[] counts = new int[14];
            for (int i = 0; i < hand.length; i++) {
                counts[hand[i]]++;
            }

            // check for four of a kind
            boolean fourOfAKind = false;
            for (int i = 1; i <= 13; i++) {
                if (counts[i] == 4) {
                    fourOfAKind = true;
                    break;
                }
            }

            if (fourOfAKind) {
                fourOfAKindCount++;
            }
        }

        System.out.println(fourOfAKindCount +
                " total Four-of-a-Kinds after 8,000 deals.");
    }

    public static void partTwo() {
        Random rand = new Random();
        int[][] grid = new int[5][5];

        // populate with card ranks
        for (int[] grid1 : grid) {
            for (int col = 0; col < grid1.length; col++) {
                grid1[col] = rand.nextInt(13) + 1;
            }
        }

        // print 2d array
        for (int[] grid1 : grid) {
            for (int col = 0; col < grid1.length; col++) {
                System.out.print(grid1[col] + " ");
            }
            System.out.println();
        }

        int rowFourKinds = 0;
        int colFourKinds = 0;
        int diagFourKinds = 0;

        // check rows
        for (int row = 0; row < 5; row++) {
            int[] counts = new int[14];
            for (int col = 0; col < 5; col++) {
                counts[grid[row][col]]++;
            }
            if (hasFourOfAKind(counts))
                rowFourKinds++;
        }

        // check columns
        for (int col = 0; col < 5; col++) {
            int[] counts = new int[14];
            for (int row = 0; row < 5; row++) {
                counts[grid[row][col]]++;
            }
            if (hasFourOfAKind(counts))
                colFourKinds++;
        }

        // check main diagonal
        int[] mainDiag = new int[14];

        for (int i = 0; i < 5; i++) {
            mainDiag[grid[i][i]]++;
        }
        if (hasFourOfAKind(mainDiag))
            diagFourKinds++;

        // check secondary diagonal
        int[] secondDiag = new int[14];
        for (int i = 0; i < 5; i++) {

            secondDiag[grid[i][4 - i]]++;
        }
        if (hasFourOfAKind(secondDiag))
            diagFourKinds++;

        System.out.println();
        System.out.println("There are " + rowFourKinds + " row Four-of-a-Kinds");
        System.out.println("There are "
                + colFourKinds + " column Four-of-a-Kinds");
        System.out.println("There are " + diagFourKinds + " diagonal Four-of-a-Kinds");
    }

    public static boolean hasFourOfAKind(int[] counts) {
        for (int i = 1; i <= 13; i++) {
            if (counts[i] == 4) {
                return true;
            }
        }
        return false;
    }
}