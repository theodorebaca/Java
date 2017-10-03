/*
Name: Theodore Baca
Email: TheodoreBaca@gmail.com
File: Driver.java
Date: 6/10//16
Description: A record keeper that can store Name, Phone Number, Address, E-Mail Address, Website Address etc. of many people to a file.
The records can be accessed again and can be searched to find a specified person. Use the Java containers to accomplish this project.
 */

import java.util.*;
import java.io.*;

public class Driver {

    private static Scanner in = new Scanner(System.in);

    private Driver() {
        bookEntry = new Vector<>();
    }

    private Vector<Entry> bookEntry;

    private void addEntry(Entry c) {
        bookEntry.addElement(c);
    }


    private void printVector() {
        System.out.println("The entries so far are: ");
        for (int i = 0; i < bookEntry.size(); i++) {
            (bookEntry.elementAt(i)).printEntry();
            System.out.println();
        }
    }

    private void writeVector() {
        String fileName = "records.txt";
        try {
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            for (int i = 0; i < bookEntry.size(); i++) {
                bufferedWriter.write(bookEntry.elementAt(i).getName());
                bufferedWriter.newLine();
                bufferedWriter.write(bookEntry.elementAt(i).getNumber());
                bufferedWriter.newLine();
                bufferedWriter.write(bookEntry.elementAt(i).getAddress());
                bufferedWriter.newLine();
                bufferedWriter.write(bookEntry.elementAt(i).getEmail());
                bufferedWriter.newLine();
                bufferedWriter.write(bookEntry.elementAt(i).getWebsite());
                bufferedWriter.newLine();
                bufferedWriter.newLine();

            }
            bufferedWriter.close();
            System.out.println("Writing to " + fileName + " complete.");
        } catch (IOException ex) {
            System.out.println("Error writing to file " + fileName);
        }

    }


    private void searchBook() {
        System.out.println("Enter the name you would like to search for: ");
        in.nextLine();
        String name = in.nextLine();
        for (int i = 0; i < bookEntry.size(); i++) {
            if (bookEntry.elementAt(i).getName().equals(name)) {
                bookEntry.elementAt(i).printEntry();
            }
        }
    }

    private void readVector() {
        String fileName = "records.txt";
        String line, blank, name, number, address, email, website;
        try {

            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            while ((line = bufferedReader.readLine()) != null) {
                name = line;
                number = bufferedReader.readLine();
                address = bufferedReader.readLine();
                email = bufferedReader.readLine();
                website = bufferedReader.readLine();
                blank = bufferedReader.readLine();
                addEntry(new Entry(name, number, address, email, website));
            }

            System.out.println("Read successful.");
            bufferedReader.close();

        } catch (FileNotFoundException ex) {
            System.out.println("Unable to open " + fileName);
        } catch (IOException ex) {
            System.out.println("Error reading " + fileName);
        }
    }

    private void fillVector() {
        String name, number, address, email, website;
        System.out.println("Enter name: ");
        in.nextLine();
        name = in.nextLine();
        System.out.println("Enter number: ");
        number = in.nextLine();
        System.out.println("Enter address: ");
        address = in.nextLine();
        System.out.println("Enter email address: ");
        email = in.nextLine();
        System.out.println("Enter website address: ");
        website = in.nextLine();
        addEntry(new Entry(name, number, address, email, website));
    }

    public static void main(String[] args) {
        Driver book = new Driver();
        int choice;
        while (true) {
            System.out.println("Select from the following choices: ");
            System.out.println("1. Read in a txt file. ");
            System.out.println("2. Add a new entry.");
            System.out.println("3. Search for an entry by name");
            System.out.println("4. Print all entries.");
            System.out.println("5. Print all entries to txt file.");
            System.out.println("6. Quit");
            choice = in.nextInt();

            if (choice == 1) {
                book.readVector();
            }
            if (choice == 2) {
                book.fillVector();
            }
            if (choice == 3) {
                book.searchBook();
            }
            if (choice == 4) {
                book.printVector();
            }
            if (choice == 5) {
                book.writeVector();
            }
            if (choice == 6){
                break;
            }
        }
    }
}




