/*
It is a well-known phenomenon that most people are easily able to read a text whose words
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

import java.util.Random;
import java.util.Scanner;
import java.lang.Math;

public class Ch5P5
{
	public static void main(String args[])
	{
	Scanner in = new Scanner(System.in);

	String word = ("");
	int choice;
//	Random r = new Random();
//	do
//	{
		
		System.out.println("Input a word of at least 4 letters to have scrambled:");
		word = in.nextLine();
		String scrambledWord = wordScrambler(word);
		System.out.println("The scrambled word is: " + scrambledWord);
		System.out.println("Type 1 to scramble a different word");
		choice = in.nextInt();
//	}while(choice == 1);

	}




/*
	private static String getRandomBetween(int low, int high)
	{
	//	double d = Math.random();
	//	double range = (d * (high - low + 1)) + low;
	//	int rand = (int)range;
		int rand = (int)((Math.random() * (high - low + 1)) + low);
		return rand;
	}

Scrambles words
@param word is the word being scrambled

	private static String wordScrambler(String word)
//public static String wordScrambler(String word)
	{
		String scramble;
		int j;
		if(word.length() > 3)	//Only scrambles words that have more than three letters
		{
			int rand1 = getRandomBetween(2 , word.length() - 2);
			rand1 = rand1 - 1;
			int rand2 = getRandomBetween(rand1 + 1, word.length() -1);
			rand2 = rand2 - 1;
		
			for (int i=0; i<word.length(); i++)
			{
				if (i == rand1)
				{
				scramble = scramble + word.charAt(rand2);
				}
				else if (i == rand2)
				{
					scramble = scramble + word.charAt(rand1);
				}
				else
				{
					scramble = scramble + word.charAt(i);
				}
			}
		}
		//char [] a =  word.toCharArray();	
///	for(int i = 0; i<a.length-2; i++)
//		{

//		j = random.nextInt(a.length-2);

//		char temp = a[i]; a[i] = a[j]; a[j] = temp;
//		}	
//		scramble = new String ( a );
		else
		{
			scramble = word;
		}
	
		return scramble;
	
	}
}
*/
