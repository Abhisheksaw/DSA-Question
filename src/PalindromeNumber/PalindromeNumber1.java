package PalindromeNumber;

import java.util.Scanner;

public class PalindromeNumber1 {

    public static boolean palindromeNumber(int x){
        if (x<0){
            return false;
        }

        int n=x;
        int revNum=0;

        while (n>0){
            int last=n%10;
            revNum=revNum*10+last;
            n=n/10;
        }
        if (revNum==x){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        System.out.print("Enter Palindrome Number: ");
        int x = kb.nextInt();
        boolean result=palindromeNumber(x);

        System.out.println(result);
    }
}