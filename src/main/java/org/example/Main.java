package org.example;

import java.util.Arrays;

import static org.example.color.*;

public class Main {
    public static final String BG_YELLOW = "\u001B[43m";

    public static void main(String[] args) {
        System.out.println(RED + "Quest *1*" + RESET);
        //Quest *1*
        int ass = 10;
        byte bita = 11;
        short shortiki = 22;
        long d = 55;
        float e = 33F;
        double off = 34;
        char guy = '3';
        boolean h = true;
        System.out.println("int a = " + ass);
        System.out.println("byte b = " + bita);
        System.out.println("short c = " + shortiki);
        System.out.println("long d = " + d);
        System.out.println("float e = " + e);
        System.out.println("double f = " + off);
        System.out.println("char g = " + guy);
        System.out.println("boolean = " + h);

        System.out.println(CYAN + "Quest *2* " + RESET);
        //Quest *2*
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

        System.out.println(RED + "Quest *6*" + RESET);
        //Quest *6*
        int bananasWeight = 5 * 80;
        int milkWeight = 200 * 105 / 100;  // 200 мл * (105 г / 100 мл)
        int iceCreamWeight = 2 * 100;
        int eggsWeight = 4 * 70;

        System.out.println(YELLOW);
        int totalGrams = bananasWeight + milkWeight + iceCreamWeight + eggsWeight;
        double totalKilograms = totalGrams / 1000.0;
        System.out.println("Общий вес завтрака:");
        System.out.println(totalGrams + " грамм");
        System.out.println(totalKilograms + " килограмм");
        System.out.println(RESET);

        System.out.println(GREEN + "Quest *7*" + RESET);
        //Quest *7*
        double totalWeightToLose = 7.0; // кг
        double dailyLoss1 = 0.250; // 250 грамм в день (в кг)
        double dailyLoss2 = 0.500; // 500 грамм в день (в кг)
        int daysFor250g = (int) Math.ceil(totalWeightToLose / dailyLoss1);
        int daysFor500g = (int) Math.ceil(totalWeightToLose / dailyLoss2);
        double averageDays = (daysFor250g + daysFor500g) / 2.0;
        System.out.println(YELLOW);
        System.out.println("При потере 250 грамм в день потребуется дней: " + RESET + daysFor250g);
        System.out.println(CYAN);
        System.out.println("При потере 500 грамм в день потребуется дней: " + RESET + daysFor500g);
        System.out.println(GREEN);
        System.out.println("Среднее количество дней для похудения: " + RESET + averageDays);

        System.out.println(CYAN + "Quest *8* " + RESET);
        //Quest *8*

        double Mary, Denis, Cris;
        Mary = 67760;
        Denis = 83690;
        Cris = 76230;
        double OnePercent = 100;
        double TenPercent = 10;
        double paydayAfterBonuseOne = Mary / OnePercent * TenPercent;
        double paydayAfterBonuseTwo = Denis / OnePercent * TenPercent;
        double paydayAfterBonuseThree = Cris / OnePercent * TenPercent;

        System.out.println(GREEN);
        System.out.println("Marys povishena na  : " + " " + RESET + paydayAfterBonuseOne + "rubbles");
        System.out.println(PURPLE);
        System.out.println("Denis payday povishen na : " + " " + RESET + paydayAfterBonuseTwo + "rubbles");
        System.out.println(CYAN);
        System.out.println("Cris payday povishen na : " + " " + RESET + paydayAfterBonuseThree + "rubbles");
        double MaryAfterUp = Mary + paydayAfterBonuseOne;
        double DenAfterUp = Denis + paydayAfterBonuseTwo;
        double CrisAfterUp = Cris + paydayAfterBonuseThree;
        double Raznitsa1 = MaryAfterUp - Mary;
        double Raznitsa2 = DenAfterUp - Denis;

        double Raznitsa3 = CrisAfterUp - Cris;

        System.out.println(YELLOW + "Mary payday : " + RESET + MaryAfterUp);
        System.out.println(GREEN + "Den payday : " + RESET + DenAfterUp);
        System.out.println(CYAN + "Cris payday : " + RESET + CrisAfterUp);
        System.out.println(YELLOW);
        System.out.println("Marys payday Raznitsa : " + " " + RESET + Raznitsa1);
        System.out.println(RED);
        System.out.println("Denis payday Raznitsa : " + " " + RESET + Raznitsa2);
        System.out.println(BLUE);
        System.out.println("Cris payday Raznitsa : " + " " + RESET + Raznitsa3);

        System.out.println(RED + "Quest *9*" + RESET);
        //Quest *9*




    }
}