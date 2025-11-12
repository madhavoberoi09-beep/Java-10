import java.util.Scanner;
public class Main {
    private static final int GRID_SIZE = 9;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SUDOKU SOLVER ===");
        System.out.println("Choose difficulty level:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        System.out.println("4. Enter your own Sudoku");
        System.out.print("Enter choice (1-4): ");
        int choice = sc.nextInt();
        int[][] board;
        if (choice == 4) {
            board = getCustomBoard(sc);
        } else {
            board = selectBoard(choice);
        }
        System.out.println("\n=== UNSOLVED SUDOKU ===\n");
        printBoard(board);
        long startTime = System.currentTimeMillis();
        if (solveBoard(board)) {
            long endTime = System.currentTimeMillis();
            System.out.println("\n=== SOLVED SUDOKU ===\n");
            printBoard(board);
            System.out.println("\nSolved in " + (endTime - startTime) + " ms");
        } else {
            System.out.println("\nThis Sudoku puzzle cannot be solved :(");
        }
        sc.close();
    }

    private static int[][] selectBoard(int choice) {
        switch (choice) {
            case 1:
                return new int[][]{
                    {0, 0, 0, 2, 6, 0, 7, 0, 1},
                    {6, 8, 0, 0, 7, 0, 0, 9, 0},
                    {1, 9, 0, 0, 0, 4, 5, 0, 0},
                    {8, 2, 0, 1, 0, 0, 0, 4, 0},
                    {0, 0, 4, 6, 0, 2, 9, 0, 0},
                    {0, 5, 0, 0, 0, 3, 0, 2, 8},
                    {0, 0, 9, 3, 0, 0, 0, 7, 4},
                    {0, 4, 0, 0, 5, 0, 0, 3, 6},
                    {7, 0, 3, 0, 1, 8, 0, 0, 0}
                };
            case 2:
                return new int[][]{
                    {0, 0, 0, 0, 0, 0, 2, 0, 0},
                    {0, 0, 0, 6, 0, 0, 0, 0, 3},
                    {0, 7, 4, 0, 8, 0, 0, 0, 0},
                    {0, 0, 0, 0, 0, 3, 0, 0, 2},
                    {0, 8, 0, 0, 4, 0, 0, 1, 0},
                    {6, 0, 0, 5, 0, 0, 0, 0, 0},
                    {0, 0, 0, 0, 1, 0, 7, 8, 0},
                    {5, 0, 0, 0, 0, 9, 0, 0, 0},
                    {0, 0, 6, 0, 0, 0, 0, 0, 0}
                };
            case 3:
                return new int[][]{
                    {0, 0, 0, 0, 0, 0, 0, 1, 2},
                    {0, 0, 0, 0, 3, 5, 0, 0, 0},
                    {0, 0, 0, 7, 0, 0, 3, 0, 0},
                    {0, 0, 1, 0, 0, 0, 0, 6, 0},
                    {0, 0, 0, 0, 8, 0, 0, 0, 0},
                    {0, 9, 0, 0, 0, 0, 4, 0, 0},
                    {0, 0, 6, 0, 0, 7, 0, 0, 0},
                    {0, 0, 0, 4, 1, 0, 0, 0, 0},
                    {2, 8, 0, 0, 0, 0, 0, 0, 0}
                };
            default:
                System.out.println("Invalid choice! Defaulting to Medium.");
                return selectBoard(2);
        }
    }

    private static int[][] getCustomBoard(Scanner sc) {
        int[][] custom = new int[GRID_SIZE][GRID_SIZE];
        System.out.println("\nEnter your Sudoku puzzle (use 0 for empty cells):");
        for (int i = 0; i < GRID_SIZE; i++) {
            System.out.print("Enter 9 numbers for row " + (i + 1) + " (separated by spaces): ");
            for (int j = 0; j < GRID_SIZE; j++) {
                custom[i][j] = sc.nextInt();
            }
        }
        System.out.println("\nYour custom Sudoku has been loaded!\n");
        return custom;
    }

    private static void printBoard(int[][] board) {
        for (int row = 0; row < GRID_SIZE; row++) {
            if (row % 3 == 0 && row != 0) {
                System.out.println("------+-------+------");
            }
            for (int column = 0; column < GRID_SIZE; column++) {
                if (column % 3 == 0 && column != 0) {
                    System.out.print("| ");
                }
                if (board[row][column] == 0) {
                    System.out.print(". ");
                } else {
                    System.out.print(board[row][column] + " ");
                }
            }
            System.out.println();
        }
    }

    private static boolean isNumberInRow(int[][] board, int number, int row) {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (board[row][i] == number) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInColumn(int[][] board, int number, int column) {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (board[i][column] == number) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInBox(int[][] board, int number, int row, int column) {
        int localBoxRow = row - row % 3;
        int localBoxColumn = column - column % 3;
        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                if (board[i][j] == number) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isValidPlacement(int[][] board, int number, int row, int column) {
        return !isNumberInRow(board, number, row)
                && !isNumberInColumn(board, number, column)
                && !isNumberInBox(board, number, row, column);
    }

    private static boolean solveBoard(int[][] board) {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int column = 0; column < GRID_SIZE; column++) {
                if (board[row][column] == 0) {
                    for (int numberToTry = 1; numberToTry <= GRID_SIZE; numberToTry++) {
                        if (isValidPlacement(board, numberToTry, row, column)) {
                            board[row][column] = numberToTry;
                            if (solveBoard(board)) {
                                return true;
                            } else {
                                board[row][column] = 0;
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
