/**
 * File: DataTypes.java
 * Author: Theodore Baca
 * Email: TheodoreBaca@gmail.com
 * Created: 2/24/16
 * Description: Write a program that prompts the user for two integers and then prints: the sum, the difference, the product, the average, the distance (absolute value of the difference), the maximum (the larger of the two), the minimum (the smaller of the two)
*/

import java.util.Scanner;

public class DataTypes
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
      
        System.out.println("Enter the first integer");
        int num1 = in.nextInt(); 
        System.out.println("Enter the second integer");
        int num2 = in.nextInt();  
        
        double sum = num1 + num2; //Stores the sum as a double for use in average
        double average = sum/2; 
        
        System.out.println("");
        System.out.println("Sum = " + (num1 + num2));
        System.out.println("Difference = " + (num1 - num2));
        System.out.println("Product = " + (num1 * num2));
        System.out.println("Average = " + average);
        System.out.println("Distance = " + Math.abs(num1 - num2));
        System.out.println("Maximum = " + Math.max(num1, num2));
        System.out.println("Minimum = " + Math.min(num1, num2));
    }
    
}
