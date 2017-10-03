/*
File: ch6p25.java
Author: Theodore Baca
Date: 4/29/16
Email: TheodoreBaca@gmail.com
Description: Write a program that plays tic-tac-toe. The tic-tac-toe
game is played on a 3 × 3 grid as in the photo at right. The
game is played by two players, who take turns. The first
player marks moves with a circle, the second with a cross.
The player who has formed a horizontal, vertical, or diagonal
sequence of three marks wins. Your program should
draw the game board, ask the user for the coordinates of
the next mark, change the players after every successful
move, and pronounce the winner.
*/


import java.util.Scanner;

public class ch6p25
{
        static int end = 1;
        static Scanner in = new Scanner(System.in);

        public static void main(String[] args)
        {
                int userChoice = 1;
                do{                     //do while loop allows user to replay
                        char grid[][] = createGrid(); //Creates a 3x3 grid by using createGrid method
                        runGame(grid);  //runs grid through runGame method
                        userChoice = in.nextInt();      //for user to decide to play or quit
                }while(userChoice == 1);
        }

        public static char[][] createGrid()     //Creates a 3x3 array, assigning "-" to each element
        {
                char[][] array = new char[3][3];
                for (int i = 0; i < 3; i++)
                {
                for (int j = 0; j < 3; j++)
                {
                        array[i][j] = '-';
                }
                }
                return array;
        }

        public static void runGame(char[][] grid)
        {       end = 1; //to set the int back to 1 when the user replays
                do{     //Loops until there is a winner or tie
                        if (end == 1)
                        {
                                printGrid(grid);
                                player1Move(grid);
                                checkForWinner(grid);
                        }

                        if (end == 1)
                        {
                                printGrid(grid);
                                player2Move(grid);
                                checkForWinner(grid);
                        }
                }while(end == 1);
                printGrid(grid);
                System.out.println("Would you like to play again? (1 for yes or 2 for no)");
        }

        public static int checkForWinner(char[][] grid)
        {
                for (int i = 0; i < 3; i++) //checks if player 1 won horizontally
                {

                        if ((grid[i][0] == 'X') && (grid[i][1] == 'X') && (grid[i][2] == 'X'))
                        {
                                System.out.println("Player 1 is the winner");
                                end = 2;
                        }
                }
                for (int i = 0; i < 3; i++) //checks if player 1 won vertically
                {
                        if ((grid[0][i] == 'X') && (grid[1][i] == 'X') && (grid[2][i] == 'X'))
                        {
                                System.out.println("Player 1 is the winner");
                                end = 2;
                        }
                }
                if (((grid[0][0] == 'X') && (grid[1][1] == 'X') && (grid[2][2] == 'X')) //checks if player 1 won diagnolly
                        || ((grid[2][0] == 'X') && (grid[1][1] == 'X') && (grid[0][2] == 'X')))
                {
                        System.out.println("Player 1 is the winner");
                        end = 2;
                }

                for (int i = 0; i < 3; i++)
                {
                        if ((grid[i][0] == 'O') && (grid[i][1] == 'O') && (grid[i][2] == 'O')) //checks if player 2 won horizontally
                        {
                                System.out.println("Player 2 is the winner");
                                end = 2;
                        }
                }
                for (int i = 0; i < 3; i++)
                {
                        if ((grid[0][i] == 'O') && (grid[1][i] == 'O') && (grid[2][i] == 'O')) //checks if player 2 won vertically
                        {
                                System.out.println("Player 2 is the winner");
                                end = 2;
                        }
                }
                if (((grid[0][0] == 'O') && (grid[1][1] == 'O') && (grid[2][2] == 'O')) //checks if player 2 won diagnolly
                        || ((grid[2][0] == 'O') && (grid[1][1] == 'O') && (grid[0][2] == 'O')))
                {
                        System.out.println("Player 2 is the winner");
                        end = 2;
                }

                if ((grid[0][0] != '-') && (grid[0][1] != '-') && (grid[0][2] != '-') //checks to make sure all spots are filled and if so declares the game as a draw
                   && (grid[1][0] != '-') && (grid[1][1] != '-') && (grid[1][2] != '-')
                   && (grid[2][0] != '-') && (grid[2][1] != '-') && (grid[2][2] != '-'))
                {
                        System.out.println("The game is a draw");
                        end = 2;
    }
                return end;
        }
        public static void printGrid(char[][] grid)
        {
                for (int i = 0; i < 3; i++)
                {
                for (int j = 0; j < 3; j++)
                {
                        System.out.print(grid[i][j] + " ");
                }
                        System.out.println();
                }
        }

        public static void player1Move (char[][] grid)
        {
                System.out.println("Player 1: Enter the row and column to place an X");
                int row = in.nextInt() - 1;
                int col = in.nextInt() - 1;
                System.out.println();
                while (grid[row][col] != '-')
                {
                        System.out.println("This space is already filled, please enter an empty one");
                        row = in.nextInt() - 1;
                        col = in.nextInt() - 1;
                        System.out.println();
                }
                grid[row][col] = 'X';
        }

        public static void player2Move (char[][] grid)
        {
                System.out.println("Player 2: Enter the row and column to place an 0");
                int row = in.nextInt() - 1;
                int col = in.nextInt() - 1;
                System.out.println();
                while (grid[row][col] != '-')
                {
                        System.out.println("This space is already filled, please enter an empty one");
                        row = in.nextInt() - 1;
                        col = in.nextInt() - 1;
                        System.out.println();
                }
                grid[row][col] = 'O';
        }
}
                                                                                           


