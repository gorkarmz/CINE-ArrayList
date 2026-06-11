/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.cinearraylist;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author gorka
 */
public class Cinearraylist {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Integer> butacas = new ArrayList<>();

    public static void main(String[] args) {

        inicializarButacas();

        Scanner sc = new Scanner(System.in);
        int opc = 0;
        boolean exit = false;

        do {
            System.out.println("---MENU BUTACA---");
            System.out.println("----------------------------");
            System.out.println("1 VENDER ENTRADA");
            System.out.println("2 CANCELAR ENTRADA");
            System.out.println("3 MOSTRAR ESTADO DE BUTACAS-");
            System.out.println("4 CALCULAR TOTAL DE OCUPACION ");
            System.out.println("5 SALIR");
            System.out.println("Seleccionar opcion");

            opc = sc.nextInt();
            switch (opc) {

                case 1:
                    venderEntrada();
                    break;

                case 2:
                    cancelarEntrada();
                    break;

                case 3:
                    mostrarEstado();
                    break;

                case 4:
                    calcularTotal();
                    break;

                case 5:
                    exit = true;
                    break;
            }
        } while (!exit);

    }

    private static void inicializarButacas() {
        for (int i = 0; i < 11; i++) {
            butacas.add(0);

        }
    }

    public static int venderEntrada() {
        int but;

        do {
            System.out.println("Que numero de butaca quieres?");
            but = sc.nextInt();
        } while (but < 0 || but > 10);

        butacas.set(but, 1);
        System.out.println("Butaca " + but + " vendida correctamente.");

        return but;
    }

   public static void cancelarEntrada(){
    int but;
    
    do{
        System.out.println("Que numero de butaca quieres cancelar?");
        but = sc.nextInt();
    } while (but < 1 || but > 10);
    
    butacas.set(but, 0);
    System.out.println("Butaca " + but + " cancelada correctamente.");
}

    public static void mostrarEstado() {
        System.out.println(butacas);
    }

    public static void calcularTotal(){
    int total = 0;
    
    for(int i = 1; i < butacas.size(); i++){
        if(butacas.get(i) == 1){
            total++;
        }
    }
    
    System.out.println("Actualmente hay un total de " + total + " butacas ocupadas de las 10 disponibles");
}

}
