/*
Author: Theodore Baca
Project: Ch7P14
Date: 5/1/16
Email: Theodorebaca@gmail.com
Description: Using the mechanism described in Special Topic 7.1, write a program that reads
all the data from a web page and writes them to a file. Prompt the user for the web page url and the file.
 */
import java.io.File;
import java.net.URL;
import java.net.MalformedURLException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;


public class Web {

    public static void main(String args[]) throws FileNotFoundException, MalformedURLException, IOException {
        Scanner console = new Scanner(System.in);
        System.out.print("Enter URL (http://www.page.com): ");
        String webURL = console.next();
        URL url = new URL(webURL);
        System.out.print("Enter text file (filename.txt): ");
        String outputFileName = console.next();
        PrintWriter out = new PrintWriter(outputFileName);
        Scanner in = new Scanner(url.openStream());

        while (in.hasNext()) {
            String value = in.nextLine();
            out.printf("%s\n", value);
        }

        in.close();
        out.close();
    }
}
