/*
Author: Theodore Baca
File: Sieve of Eratosthenes
Email: Theodorebaca@gmail.com
Date: 5/22/16
Description: Implement the sieve of Eratosthenes: a method for computing
prime numbers, known to the ancient Greeks. This method will compute all
prime numbers up to n. Choose an n. First insert all numbers from 2 to n into a set.
Then erase all multiples of 2, except for 2. Erase all multiples of 3. Go up to root(n).
Then print the set.
 */

import java.util.*;

public class Main {
    public static int n = 100, i, j;

    public static void main(String[] args) {
        int i, j;
        Vector<Integer> intVector = new Vector<Integer>();
        for (i = 2; i < n; i++)
            intVector.add(i);
        editVector(intVector);
    }

    public static void editVector(Vector intList) {
        for (j = 2; j < Math.sqrt(n); j++)
            for (i = 0; i < intList.size(); i++) {
                int value = (Integer) intList.get(i);
                if (value % j == 0) {
                    if (value != j)
                        intList.remove(i);
                }
            }
        for (i = 0; i < intList.size(); i++) {
            System.out.print(intList.get(i) + " ");
        }
    }
}
