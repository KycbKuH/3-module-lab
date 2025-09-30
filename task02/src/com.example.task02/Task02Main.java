package com.example.task02;

public class Task02Main {
    public static void main(String[] args) {

        System.out.println(getSeason(6));

    }

    static String getSeason(int monthNumber) {

        if (monthNumber < 3 || monthNumber == 12)
        {
            return "Зима";
        }
        else if (monthNumber < 6 && monthNumber > 2)
        {
            return "Весна";
        }
        else if (monthNumber < 9 && monthNumber > 5)
        {
            return "Лето";
        }
        else
        {
            return "Осень";
        }
    }
}