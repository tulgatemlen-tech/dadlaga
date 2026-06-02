package com.example;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("side = ");
        double side = scanner.nextDouble();
        Kub kub=new Kub(side);

        System.out.printf( "Talbai = %.2f\n ", kub.getField() );
        System.out.printf("ezlehuun = %.2f\n  ", kub.getVolume());
        scanner.close();
    }
}
