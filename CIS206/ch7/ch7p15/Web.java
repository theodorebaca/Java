/*
Author: Theodore Baca
Project: Ch7P15
Email: Theodorebaca@gmail.com
Date: 5/1/16
Description: Using a mechanism described in Special Topic 7.1, write a program that reads all data from
a web page and prints all hyperlinks of the form
<a hred = "link">link text</a>
Extra credit if your program can follow the links that it finds and find links in those web pages as well.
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
            if(value.contains("<a href")) {
               value = value.substring(value.indexOf("<a href"), value.lastIndexOf("</a>") + 4 );
                out.printf("%s", value);
                out.println();
            }
        }

        in.close();
        out.close();
    }
}
