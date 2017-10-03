/*
Name: Theodore Baca
Email: TheodoreBaca@gmail.com
File: Entry.java
Date: 6/10//16
Description: A record keeper that can store Name, Phone Number, Address, E-Mail Address, Website Address etc. of many people to a file.
The records can be accessed again and can be searched to find a specified person. Use the Java containers to accomplish this project.
 */

public class Entry{
    private  String name, number, address, email, website;

    public Entry(String _name, String _number, String _address, String _email, String _website){
        name = _name;
        number = _number;
        address = _address;
        email = _email;
        website = _website;
    }

    public String getName(){
        return name;
    }

    public String getNumber(){
        return number;
    }

    public String getAddress(){
        return address;
    }

    public String getEmail(){
        return email;
    }

    public String getWebsite(){
        return website;
    }

    public void printEntry(){
        System.out.println(name);
        System.out.println(number);
        System.out.println(address);
        System.out.println(email);
        System.out.println(website);

    }

}