public class TestGame {
    public static void main(String[] args) {
        System.out.println("Testing Tic-Tac-Toe Variant Rules:");
        System.out.println("1. Player wins by getting 4 in a row");
        System.out.println("2. Player loses if they get 3 in a row before getting 4 in a row");
        System.out.println("\nTo test:");
        System.out.println("- For a win: Place 4 X's in a row horizontally, vertically, or diagonally");
        System.out.println("- For a loss: Place 3 X's in a row before getting 4");
        System.out.println("\nExample win scenario (horizontal):");
        System.out.println("Player X moves: (0,0), (0,1), (0,2), (0,3)");
        System.out.println("Player X should win after the 4th move");
        System.out.println("\nExample loss scenario (horizontal):");
        System.out.println("Player X moves: (0,0), (0,1), (0,2)");
        System.out.println("Player X should lose after the 3rd move");
    }
}