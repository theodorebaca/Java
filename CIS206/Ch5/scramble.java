/*
File: scramble.java
Author: Theodore Baca
Date: 3/16/16
Email: TheodoreBaca@gmail.com
Description: It is a well-known phenomenon that most people are easily able to read a text whose words
have two characters flipped, provided the first and last letter of each word are not changed. For example:
I dn’ot gvie a dman for a man taht can olny sepll a wrod one way. (Mark Twain)
Write a method String scramble( String word) that constructs a scrambled version of a given
word, randomly flipping two characters other than the first and last one. Then write a program that
reads words and prints the scrambled words.  The following pseudocode may help you to develop the method,
Check if word length of string is greater than 3
If word length is greater than 3
Then
Generate 2 indexes of the characters to swap
Swap the characters in the string
End If
Return the string
*/

import java.util.Scanner;
import java.util.Arrays;

public class scramble
{
	public static void main (String[] args)
	{

		String choice = "";

		do
		{
			System.out.println("Please enter a word that you would like to scramble: ");
			Scanner in = new Scanner(System.in);
			String word = in.next();
			
			word = scrambleWord(word); //runs the user inputted word through the scrambleWord method
			System.out.println("The scrambled word is: " + word);
			System.out.println("Would you like to scamble another word? (Enter y for yes)");
			choice = in.next();
			System.out.println("");
	
		} while (choice.equalsIgnoreCase("y")); //repeats while user inputs "y"
	}

/*
Scrambles the string word
@param the String word
@return the String word
*/

	public static String scrambleWord(String word)
	{
		if(word.length() < 4) //Doesn't scramble words of three or less letters
		{
			word = word;
		}

		else
		{
			char firstLetter = word.charAt(0);	//sets firstLetter = the first letter of the user's word
			char lastLetter = word.charAt(word.length() -1);	//sets lastLetter = the last letter of the users word;
			char a [] = word.toCharArray(); 	//Turns a into a char array = word
			char b [] = Arrays.copyOfRange(a, 1, word.length()-1);	//Copies part of char a (leaves off the first and last letter)
			
			int random1 = (int)(Math.random() * (b.length));
			int random2 = random1; 

			do {	//creats a new random2 so random1 != random2
				random2 = (int)(Math.random() * (b.length));
			} while(random1 == random2);

			char temp = b[random1];	//these lines swap b[random1] and b[random2]
			b[random1] = b[random2];
			b[random2] = temp;
	
			word = String.valueOf(firstLetter) +  String.valueOf(b) + String.valueOf(lastLetter);
		}
		return word;
	}
}
