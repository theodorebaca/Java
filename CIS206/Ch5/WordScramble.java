import java.util.Scanner;
import java.lang.Math;

public class WordScramble
{
   public static void main(String[] args) 
      { 
            Scanner in = new Scanner(System.in); 
          System.out.println("Please enter a word: ");
        String word = in.nextLine();
			      
            System.out.println(testScramble(args));  
       }


      public static String testScramble(String sentence)
					     {
           String scrambledSentence = "";

          int argsCount = args.length();
		          if (argsCount < 2) // no words supplied when the program was invoked? 
			{	
		            return "No words were supplied. Usage: WordScramble [your word list]";
			           }
											   	   
									       
			       	   for (int i=1; i<argsCount; i++)
		   	   {
	   		   scrambledSentence = scrambledSentence + scramble(args[i]) + " "; // added a space after each word
  	   } 
		   	   return scrambledSentence;
     } 
       private static String getRandomBetween(int low, int high)
{
	         int rand = (int)((Math.random() * (high - low + 1)) + low);  
 		 return rand;
    }
																							       
      private static String scramble(String word)
     
					     		String scrambledWord = "";
int letterCount = word.length(); // get length of word


if  (letterCount < 4) //if the word has 3 or less letters, then scramble not necessary   
			{
																																// abort function
																																		return word;
										}
																																										
																														int rand1 = getRandomBetween(2, letterCount - 2);
																														rand1 = rand1 - 1; // because the array is zero based, the second letter is word.charAt(1) etc. 
																															int rand2 = getRandomBetween(rand1 + 1, letterCount - 1); 
																															rand2 = rand2 - 1; // because of zero based array
																																																			
	for (int i = 0; i < lettersCount; i++)
	{	
																																																											if (i ==  rand1)
{
																																																													scrambledWord = scrambledWord + word.charAt(rand2);
																																																																}
	else if (i == rand2)
												{
																																																													scrambledWord = scrambledWord + word.charAt(rand1);
																																																											}
																																																														else // a letter not to be scrambled
											{
																																																																																												scrambledWord = scrambledWord + word.charAt(i);
																																																																																															} 

																																																																																																			return scrambleWord;}
																																																																																																				} 
}			}
}
