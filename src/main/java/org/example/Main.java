package org.example;

import java.util.Scanner;

public class Main {
    static int res, saciedad=6, energia=6, diversion=6, limpieza=6;
    static Scanner leer=new Scanner(System.in);
    public static void main(String[] args) {

    do{
            res=menuPrincipal();

            switch (res){

                case 1: mostrarEstado();
                break;
                case 2: accionComer();
                break;
                case 3: accionJugar();
                break;
                case 4: accionDormir();
                break;
                case 5: accionLimpiar();
                break;
            }
    }
    while( res != 0 );
    }


    private static int menuPrincipal(){

        do{
              System.out.print(   "1. Estado \n" +
                            "2. Comer \n" +
                            "3. Jugar \n" +
                            "4. Dormir \n" +
                             "5. Limpiar \n" +
                            "---------- \n" +
                            "0. Salir \n" +
                            "Seleccione una opcion del menu:");

              res=leer.nextInt();}

        while (res < 0 || res > 5);
        return res;
        }


    private static void mostrarEstado(){

        if (saciedad==0 || energia==0 || diversion==0){
            System.out.print(   "(x_x) :( Game Over ):      \n" +
                                "/|_|\\                     \n" +
                                " | |                       \n");
        }
        else if (saciedad>5 && energia>5 && diversion>5){
            System.out.print(   "(•‿•) ¡Estoy feliz!        \n" +
                                "/|_|\\                     \n" +
                                " | |                       \n");
        }
        else if (diversion<=4){
            System.out.print(    "(-︵-) Estoy aburrido     \n" +
                                 "/|_|\\¡Juega conmigo!     \n" +
                                 " | |                      \n");
        }
        else if (energia<=4){
            System.out.print(    "(-_-) Zzz                  \n" +
                                 "/|_|\\                     \n" +
                                 " | |                       \n");
        }
        else if (saciedad<=4){
            System.out.print(    "(•︵•) ¡Tengo hambre!      \n" +
                                 "/|x|\\                     \n" +
                                 " | |                       \n");
        }
    }

    private static void accionLimpiar(){

        if (limpieza==10){
            System.out.print("Estoy super limpio!");
        }
        else if (limpieza<10){
            limpieza=Math.min(limpieza+5, 10) ;
            diversion=diversion-1;
            mostrarEstado();
        }
    }

    private static void accionComer(){

        if (saciedad==10){
            System.out.print("No tengo hambre");
        }
        else if (saciedad<10){
            saciedad=Math.min(saciedad+2, 10) ;
            diversion=diversion-1;
            mostrarEstado();
        }
    }


    private static void accionJugar(){

        if (diversion<10){
            diversion=Math.min(diversion+2, 10);
            saciedad=saciedad-1;
            energia=energia-1;
            mostrarEstado();
        }else {System.out.print("Ahora no me apetece jugar");}
    }

    private static void accionDormir(){

        if (energia<10){
            energia=Math.min(energia+2, 10);
            saciedad=saciedad-3;
            diversion=diversion-2;
            mostrarEstado();
        }else {System.out.print("No tengo sueño");}
    }

}
