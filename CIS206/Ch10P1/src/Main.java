/*
Author: Theodore Baca
File: Programming project. - Using a Stack
Email: Theodorebaca@gmail.com
Date: 5/22/16
Description: Use a stack to reverse the words of a sentence. Keep reading words until you have a word that ends in a period, adding them onto a stack. When you have a word with a period, pop the words off and print them. Stop when there are no more words in the input. For example, you should turn the input
Mary had a little lamb. Its fleece was white as snow.
into
Lamb little a had mary. Snow as white was fleece its.
Pay attention to capitalization and the placement of the period
 */


import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String userInput;

        System.out.println("Enter sentences to reverse them:");
        userInput = in.nextLine();
        String[] sentSplit = userInput.split("\\."); //Splits the string, using '.' as a delimiter
        System.out.println("The reversed input: ");
        for (int i = 0; i < sentSplit.length; i++) {
            stringRev(sentSplit[i]);
        }
    }

    public static void stringRev(String sentSplit) {
        int i;
        String temp;
        Stack<String> Stack1 = new Stack<String>(); //creates a stack of strings
        String[] wordSplit;
        sentSplit = sentSplit.trim(); //omits leading and trailing whitespace
        wordSplit = sentSplit.split(" "); //uses " " as a delimiter and splits string into individual words.
        for (i = 0; i < wordSplit.length; i++) { //pushes each word onto stack
            Stack1.push(wordSplit[i]);
        }

        i = 0;
        while (!Stack1.empty()) {
            if (i == 0) {
                temp = Stack1.pop();
                temp = temp.substring(0, 1).toUpperCase() + temp.substring(1);
            } else if (i == (wordSplit.length - 1)) {
                temp = Stack1.pop();
                temp = temp.toLowerCase();
            } else
                temp = Stack1.pop();

            System.out.print(temp);
            if (i != wordSplit.length - 1)
                System.out.print(" ");
            i++;
        }
        System.out.print(". ");
    }
}