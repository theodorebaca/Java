/*
Author: Theodore Baca
File: Driver.java
Date: 4/19/16
Email: TheodoreBaca@gmail.com
Description: Write a class Bug that models a bug moving along a horizontal line. The bug moves
either to the right or left. Initially, the bug moves to the right, but it can turn to
change its direction. In each move, its position changes by one unit in the current
direction. Provide a constructor
public Bug(int initialPosition)
and methods
• public void turn()
• public void move()
• public int getPosition()
Sample usage:
Bug bugsy = new Bug(10);
bugsy.move(); // Now the position is 11
bugsy.turn();
bugsy.move(); // Now the position is 10
Your main method should construct a bug, make it move and turn a few times, and
print the actual and expected positions.
*/

public class Driver
{
	public static void main(String[] args)
	{
		char[] array = createLine();
		Bug myBug = new Bug(15);

		System.out.println("The initial position is: " + myBug.getPosition());
		int position = myBug.getPosition();
		
		printLine(array, position);

		myBug.move();		
		position = myBug.getPosition(); 
		printLine(array, position);
		
		myBug.move();
		position = myBug.getPosition();
		printLine(array, position);

		myBug.move();
		position = myBug.getPosition();
		printLine(array, position);
		
		myBug.turn();

		myBug.move();
		position = myBug.getPosition();
		printLine(array, position);
		
		myBug.turn();

		myBug.move();
		position = myBug.getPosition();
		printLine(array, position);

		System.out.println("The expected position is: " + myBug.getPosition());
	}
	
	public static char[] createLine() {
		char[] a = new char[30];
		int i;
		
		for (i = 0; i < 30; i++)
			a[i] = '_';
		return a;
	}
	public static void printLine(char[] array, int position)
	{
		Bug myBug;
		array[position] = 'X';
		for (int i = 0; i < 30; i++)
			System.out.print(array[i] + " ");

		System.out.println();
		
		array[position] = '_';
	}
}
