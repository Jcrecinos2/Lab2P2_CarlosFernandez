/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p2_carlosfernandez;

import java.util.ArrayList;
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
        ArrayList<Fruta> inventarioDeFrutas = new ArrayList<>();
        ArrayList<Licuado> inventarioDeLicuados = new ArrayList<>();
        soyElMenu(inventarioDeFrutas, inventarioDeLicuados);
    }//FIN del main

    public static void soyElMenu(ArrayList<Fruta> inventarioDeFrutas, ArrayList<Licuado> inventarioDeLicuados) {
        System.out.println("=========MENU========");
        System.out.println("1. Casa de Frutas");
        System.out.println("2. Graficador");
        System.out.println("3. Salir");
        System.out.println();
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
                    System.out.println();

                    System.out.println("Capital Disponible: " + Capital);
                    System.out.print("Escoja la opcion que desee: ");

                    seleccion = entrada.nextInt();
                    entrada.nextLine();

                    switch (seleccion) {
                        case 1 -> {
                            if (Capital > 20) {
                                Fruta fruta = new Fruta();
                                System.out.print("Ingrese el nombre de la fruta: ");
                                fruta.setNombre(entrada.nextLine());
                                System.out.print("Ingrese el Peso de la fruta en gramos: ");
                                fruta.setGramos(entrada.nextDouble());

                                if (fruta.Valido()) {
                                    inventarioDeFrutas.add(fruta);
                                    Capital -= 20;
                                } else {
                                    System.out.println("Peso invalido no se agrego la fruta");
                                }

                            } else {
                                System.out.println("ERROR: ya no tiene capital ");
                            }

                        }//FIN del case 1 
                        case 2 -> {
                            System.out.println("Frutas en existencia");
                            for (Fruta inventario : inventarioDeFrutas) {
                                System.out.println(inventario);
                            }

                        }//FIN del case 2 
                        case 3 -> {
                            if (inventarioDeFrutas.size() < 3) {
                                System.out.println("No tiene suficientes frutas para hacer un licuado");
                            } else {
                                inventarioDeFrutas.get(0);
                                inventarioDeFrutas.get(1);
                                inventarioDeFrutas.get(2);

                            }
                        }//FIN del case 3
                    }//FIN switch casa de frutas 

                } while (!salir);
                soyElMenu(inventarioDeFrutas, inventarioDeLicuados);
            }//FIN del case 1
            case 2 -> {
                System.out.println("======GRAFICADOR=======");
                soyElMenu(inventarioDeFrutas, inventarioDeLicuados);
            }//FIN del case 2
        }//FIN del switch general
    }//FIN metodo menu 

}//FIN de la clase 
