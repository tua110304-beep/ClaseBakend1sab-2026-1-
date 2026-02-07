package costumer_system;

import java.util.Scanner;

public class Sellingsystem
{
    static Scanner sc = new Scanner(System.in);

    static int id;
    static String description;
    static double price;
    static int quantity;
    static boolean state;



    public static void main(String[] args)

    {createProducts();}

    public static void createProducts()
    {
        System.out.println("ingresa el id");
        id = sc.nextInt();

        System.out.println("ingrese la description");
        description = sc.next();

    }


}
