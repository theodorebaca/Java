import java.util.Random;
import java.util.Scanner;

public class SentenceScrambler
{
	public static void main(String[] args)
	{
		do{
			String word = readWord();
			int worldLength = scrambledWord(word);
		}	
		while(readWord().equalsIgnoreCase("Stop"));
	}

	public static String readWord()
	{
		Scanner in = new Scanner(System.in);
		System.out.print("Please enter your word ");
		String word = in.next();
		return word;
	}

	public static int scrambledWord (String word)
	{
	String lettersToScramble = word.substring(1, word.length() - 2);
	char firstLetter = word.charAt(0);
	char lastLetter = word.charAt(word.length() - 1);

	String scrambledLetters = "";
	Random rn = new Random();

	while (lettersToScramble.length() > 0) {
	    // Pick a letter at random from lettersToScramble
	        int i = rn.nextInt(lettersToScramble.length());
		    char randomLetter = lettersToScramble.charAt(i);

		        // Add the random letter to the new string
			    scrambledLetters += randomLetter;

			        // Remove the character from the remaining lettersToScramble
				    String firstHalf;
				        String secondHalf;
					    try {
					            firstHalf = lettersToScramble.substring(0, i - 1);
						        } catch (IndexOutOfBoundsException ex) {
							        firstHalf = "";
								    }
								        try {
									        secondHalf = lettersToScramble.substring(i + 1);
										    } catch (IndexOutOfBoundsException ex) {
										            secondHalf = "";
											        }
												    lettersToScramble = firstHalf + secondHalf;
												    }

												    // scrambledLetters should now contain all the letters from lettersToScramble, with their order scrambled.
												    String scrambledWord = firstLetter + scrambledLetters + lastLetter;

												    System.out.print(scrambledWord);
												    return 0;
												   }

}
