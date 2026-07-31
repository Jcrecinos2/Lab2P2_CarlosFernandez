/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p2_carlosfernandez;

import java.util.Scanner;

/**
 *
 * @author cdfer
 */
public class Lab2P2_CarlosFernandez {

    /**
     * @param args the command line arguments
     */
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        // TODO code application logic here
        
        soyElMenu();
    }//FIN del main

    public static void soyElMenu() {
        System.out.println("=========MENU========");
        System.out.println("1. Casa de Frutas");
        System.out.println("2. Graficador");

        System.out.println("3. Salir");
        System.out.print("Escoja la opcion que desee: ");
        int opcion = 0;
        opcion = entrada.nextInt();
        entrada.nextLine();

        switch (opcion) {
            case 1 -> {
                System.out.println("BIENVENIDO A LA CASA DE FRUTAS");
                boolean salir = false;
                int Capital = 100;
                int seleccion = 0;
                do {
                    System.out.println("1. Agregar frutas (-20 lempiras)");
                    System.out.println("2. Ver Frutas");
                    System.out.println("3. Crear Licuado (-3 frutas)");
                    System.out.println("4. Vender Licuado");
                    System.out.println("5. Ver Licuado");
                    System.out.println("6. Salir");

                    System.out.println("Capital Disponible: " + Capital);

                    seleccion = entrada.nextInt();
                    entrada.nextLine();

                    switch (opcion) {
                        case 1 -> {
                            

                        }
                    }//FIN switch casa de frutas 

                } while (salir);
            }//FIN del case 1
            case 2 -> {
                System.out.println("======GRAFICADOR=======");
            }
        }//FIN del switch general
    }//FIN metodo menu 

}//FIN de la clase 
