package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
// 1 Write a Java method to find the smallest number among three
//    numbers.
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the first number: ");
        int fNum = input.nextInt();
        System.out.print("Please enter the second number: ");
        int sNum = input.nextInt();
        System.out.print("Please enter the third number: ");
        int thNum = input.nextInt();
        smallestNumber(fNum, sNum, thNum);

        //  2 Write a Java method that check if the entered number is negative or
        //  positive or zero.
        System.out.print("Please enter a number to check the type of it: ");
        int check1 = input.nextInt();
        check(check1);

        // 3 Write a Java method to check whether a string is a valid password.
        //      Password rules:
        //      A password must have at least ten characters. A
        //      password consists of only letters and digits. A
        //      password must contain at least two digits.
        input.nextLine();
        System.out.print("Please enter a password: ");
        String pass = input.nextLine();
        password(pass);
    }

    // start a method
    public static void smallestNumber(int num1, int num2, int num3) {
        if (num1 < num2 && num1 < num3) {
            System.out.println("Number 1 is smallest " + num1);
        } else if (num2 < num1 && num2 < num3) {
            System.out.println("Number 2 is smallest " + num2);
        } else if (num3 < num1 && num3 < num2) {
            System.out.println("Number 3 is smallest " + num3);
        } else {
            System.out.println(" Numbers are equal ");
        }
    }

    // q2
    public static void check(int num) {

        if (num > 0) {
            System.out.println("The number " + num + " is positive");
        } else if (num < 0) {
            System.out.println("The number " + num + " is negative");
        } else {
            System.out.println("The number you enter is zero");
        }
    }

    // q3
    public static boolean  password(String password) {
        if (password.length() < 10) {
            System.out.println("Password must have at least ten characters");
            return false;
        }
        int count = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            } if(count < 2) {
                return false;
            }
        }  return true;
    }
    }