package Lessons.unclassified;

import java.io.*;
public class ConsoleTest
{
    public static void main(String[]args)
    {
        Console input1=System.console();
        System.out.println("please enter an number");
        String s=input1.readLine();
        //input1.printf(s,"your number is %d\n");
        System.out.println("your number is "+s);


    }
}
