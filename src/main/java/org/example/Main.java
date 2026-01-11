package org.example;

import java.util.Scanner;

public class Main {
    static int res;
    public static void main(String[] args) {

    do{
            res=menuPrincipal();}

    while( res != 0 );
    }

    private static int menuPrincipal(){
    Scanner leer=new Scanner(System.in);

    do{
        System.out.print(   "1. Estado \n" +
                            "2. Comer \n" +
                            "3. Jugar \n" +
                            "4. Dormir \n" +
                            "---------- \n" +
                            "0. Salir \n" +
                            "Seleccione una opcion del menu:");

        res=leer.nextInt();}

    while (res < 0 || res > 4);
    return res;
    }
}
