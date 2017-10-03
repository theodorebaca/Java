/*
Author: Theodore Baca
File: Main
Email: Theodorebaca@gmail.com
Date: 5/5/16
Description: Declare an interface Filter as follows:
    public interface Filter
    {
        boolean accept(Object x);
    }
Write a method
    public static ArrayList<Object> collectAll(ArrayList<Object> objects, Filter f)
that returns all objects in the objects array that are accepted by the given filter.
Provide class ShortWordFilter whose filter method accepts all strings of length < 5.
Then write a program that reads all words from System.in, puts them into an ArrayList<Object>,
calls collectAll, and prints a list of the short words.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Object> list = new ArrayList<Object>();
        String input;
        String endInput = "~";
        System.out.println("Input the words you wish to filter. ('~' when finished)");

        while (true){
            input = in.next();
            if(input.equalsIgnoreCase(endInput)){
                break;
            }
            list.add(input);
        }

        in.close();

        Filter ShortWordFilter = new ShortWordFilter();
        ArrayList<Object> filtered = collectAll(list, ShortWordFilter); //creates a new filtered array
        System.out.println("\nThe filtered list: ");
        for(Object x: filtered){
            System.out.println(x);
        }
    }

    public static ArrayList<Object> collectAll(ArrayList<Object> objects, Filter f){

        ArrayList<Object> returnList = new ArrayList<Object>();
        for(Object x: objects){
            if(f.accept(x))
                returnList.add(x);
        }
        return returnList;
    }
}