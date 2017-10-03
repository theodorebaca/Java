/*
Author: Theodore Baca
File: Filter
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

public interface Filter {
    boolean accept(Object x);
}