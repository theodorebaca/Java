/*
File: ch6p24.java
Author: Theodore Baca
Date: 4/29/16
Email: TheodoreBaca@gmail.com
Description: A theater seating chart is implemented as a two-dimensional array of ticket prices,
like this:
10 10 10 10 10 10 10 10 10 10
10 10 10 10 10 10 10 10 10 10
10 10 10 10 10 10 10 10 10 10
10 10 20 20 20 20 20 20 10 10
10 10 20 20 20 20 20 20 10 10
10 10 20 20 20 20 20 20 10 10
20 20 30 30 40 40 30 30 20 20
20 30 30 40 50 50 40 30 30 20
30 40 50 50 50 50 50 50 40 30
Write a program that prompts users to
pick either a seat or a price. Mark sold
seats by changing the price to 0. When
a user specifies a seat, make sure it is
available. When a user specifies a price,
find any seat with that price.
*/

import java.util.Scanner;

public class ch6p24
{
        public static void main(String[] args)
        {
                int[][] seats = createGrid(); //Creates the grid
                userSelect(seats); //runs the userSelect method
        }

        public static int[][] createGrid()
        {
                int[][] array = { //Creates a 9x10 array
                {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                {10, 10, 10, 10, 10, 10, 10, 10, 10, 10},
                {10, 10, 20, 20, 20, 20, 20, 20, 10, 10},
                {10, 10, 20, 20, 20, 20, 20, 20, 10, 10},
                {10, 10, 20, 20, 20, 20, 20, 20, 10 ,10},
                {20, 20, 30, 30, 40, 40, 30, 30, 20, 20},
                {20, 30, 30, 40, 50, 50, 40, 30, 30, 20},
                {30, 40, 50, 50, 50, 50, 50, 50, 40, 30},
                };
                return array;
        }

        public static void userSelect(int[][] seats) //Allows users to sort by price or seats and runs corresponding method
        {
                int choice = 1;
                Scanner in = new Scanner(System.in);
                do{ //Allows user to continue or exit
                        printGrid(seats);
                        System.out.println("Would you like to select a seat or price? (Enter 1 for seat or 2 for price)");
                        choice = in.nextInt();
                        if (choice == 1) //If user unputs 1 it sorts by seats
                        {
                                bySeats(seats);
                        }

                        if (choice == 2) //If user inputs 2 it sorts by price
                        {
                                byPrice(seats);
                        }
                        System.out.println("Would you like to puchase another set? (1 for yes or 2 for no)");
                        choice = in.nextInt(); //Int that determines if program continues or exits
                        if (choice == 2)
                                System.exit(1);
                }while (choice == 1);
        }

        public static void printGrid(int[][] seats)
        {
                for (int i = 0; i < 9; i++) //runs through 9 rows
                {
                for (int j = 0; j < 10; j++) //runs through 10 columns
                {
                        System.out.print(seats[i][j] + " "); //Prints price and a space
                        if (seats[i][j] == 0)   //When price = 0 an extra space is added for a clean appearance
                                System.out.print(" ");
                }
                System.out.println();
                }
        }

        public static void bySeats(int[][] seats) //This will allow the user to input a seat to view price and purchase
        {
                Scanner in = new Scanner(System.in);
                int row, col;
                int choice;
        do{ //loops allowing user to view multiple seats without purchasing them
                System.out.println("Enter the seat to reveal the price (Enter seat row then column");
                row = in.nextInt() -1; // subtracts one from user input since array starts with 0 and not 1
                col = in.nextInt() - 1;


                if (seats[row][col] == 0 ) //checks to see if selected seat is taken and prompts for new seat entry
                {
                        do{
                                System.out.println("This seat is taken, try a different one");
                                row = in.nextInt() - 1;
                                col = in.nextInt() - 1;
                        }while(seats[row][col] == 0);
                }
                System.out.println("The price of the seat is: " + seats[row][col]);
                System.out.println("Would you like to purchase this set? (Enter 1 for yes or 2 for no)");

                choice = in.nextInt();
        }while(choice == 2);
                if (choice == 1)
                        seats[row][col] = 0;
                System.out.println("You have purchased seat " + (row + 1) + ", " + (col + 1));
        }

        public static void byPrice(int[][] seats) //method allows the user to input a price and view all available seats
        {
                Scanner in = new Scanner(System.in);

                System.out.println("Enter the price to reveal available seats");
                int price = in.nextInt();
                for (int i = 0; i < seats.length; i++) //runs through the columns and rows looking for seats with this price
                for (int j = 0; j < seats.length; j++)
                {
                        if (seats[i][j] == price)
                        {
                                System.out.println("Seat row: " + (i + 1) + ", column: " + (j + 1)); //outputs the seat. adds one to seat row and column since array starts with 0
                        }
                }
                System.out.println("Enter the seat number you would like to purchase (Enter row then column)");
                int row = in.nextInt() - 1;
                int col = in.nextInt() - 1;

                if (seats[row][col] == 0) //checks to make sure seat isn't taken
                {
                        do{
                                System.out.println("This seat is taken, try a different one");
                                row = in.nextInt() - 1;
                                col = in.nextInt() - 1;
                        }while(seats[row][col] == 0);
                }
                seats[row][col] = 0;
                System.out.println("You have purchased seat " + (row + 1) + ", " + (col + 1));

        }
}
