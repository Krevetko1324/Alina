package org.example;

import java.util.Arrays;

import static org.example.color.*;

public class Main {
    public static final String BG_YELLOW = "\u001B[43m";

    public static void main(String[] args) {
        System.out.println(RED + "Quest *1*" + RESET);
        //Quest *1*
        //int a = 10;
        //byte b = 11;
        //short c = 22;
        long d = 55;
        float e = 33F;
        //double f = 34;
        //char g = '3';
        boolean h = true;
        //System.out.println("int a = " + a );
        //System.out.println("byte b = " + b);
        //System.out.println("short c = " + c);
        System.out.println("long d = " + d);
        System.out.println("float e = " + e);
        //System.out.println("double f = " + f);
        //System.out.println("char g = " + g);
        System.out.println("boolean = " + h);

        System.out.println(CYAN + "Quest *2* " + RESET); //Quest *2*
        double f = 27.12;
        long g = 987678965549l;
        System.out.println(g);
        double i = 2.786;
        int q = 586;
        long z = -159;
        System.out.println(z);
        short j = 27897;
        int zhaba = 67;

        System.out.println(YELLOW + "Quest *3*" + RESET);
        //Quest *3*
        int a, b, c, summary;
        a = 23;
        b = 27;
        c = 30;
        summary = 480;
        System.out.println(480 / (a + b + c));

        System.out.println(GREEN + "Quest *4*" + RESET);
        //Quest *4*
        int minute = 8;
        int twentyMinute = 8 * 20;
        int oneThousandForteenMinute = 8 * 1440;
        int threeDay = 8 * 1440 * 3;
        int month = 8 * 1440 * 30;
        System.out.println(BLUE + "20 min = " + RESET + twentyMinute + RED + "  " + " 1440 min = "
                + RESET + oneThousandForteenMinute + YELLOW + " " + " 3 day = " + RESET + threeDay +
                PURPLE + " " + " 1 month = " + RESET + month + " ");

        System.out.println(PURPLE + "Quest *5*" + RESET);
        //Quest *5*
        int sum = 120, white = 2, brown = 4;
        System.out.println(GREEN + "Color banks quanity = " + RESET + sum);
        System.out.print(RED);
        int sumOfClasses = sum / (white + brown);
        System.out.println("sumOfClasses = " + RESET + sumOfClasses);
        System.out.print(RESET);
        System.out.print(GREEN);
        int colorQuanityWhite = sumOfClasses * white;
        System.out.println("colorQuanityWhite = " + RESET + colorQuanityWhite);
        System.out.print(CYAN);
        int colorQuanityBlack = sumOfClasses * brown;
        System.out.println("colorQuanityBlack = " + RESET + colorQuanityBlack);


    }
}