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
                                System.out.println("ERROR: ya no tiene capital suficiente ");
                            }

                        }//FIN del case 1 
                        case 2 -> {
                            System.out.println("Frutas en existencia");
                            for (Fruta inventario : inventarioDeFrutas) {
                                System.out.println(inventario);
                            }

                        }//FIN del case 2 
                        case 3 -> {
                            Licuado licuado = new Licuado();
                            if (inventarioDeFrutas.size() < 3) {
                                System.out.println("No tiene suficientes frutas para hacer un licuado");
                            } else {
                                double gramos1 = inventarioDeFrutas.get(0).getGramos();
                                double gramos3 = inventarioDeFrutas.get(1).getGramos();
                                double gramos2 = inventarioDeFrutas.get(2).getGramos();
                                double gramosLC = gramos1 + gramos2 + gramos3;
                                licuado.setGramos(gramosLC);
                                licuado.setPrecio(gramosLC * 0.67);
                                inventarioDeLicuados.add(licuado);

                                inventarioDeFrutas.remove(2);
                                inventarioDeFrutas.remove(1);
                                inventarioDeFrutas.remove(0);

                            }//FIN if else validacion 
                        }//FIN del case 3
                        case 4 -> {
                            if (inventarioDeLicuados.isEmpty()) {
                                System.out.println("No hay licuados para vender aun");
                            } else {
                                System.out.println("Se ha vendido el licuado 1");
                                double Ganancia = inventarioDeLicuados.get(0).getPrecio();
                                System.out.println("Ha ganado un total de: " + Ganancia + " lempiras");
                                Capital += Ganancia;
                                inventarioDeLicuados.remove(0);
                            }
                        }//FIN del case 4
                        case 5 -> {
                            System.out.println("Licuados en Existencia");
                            for (Licuado inventarioDeLicuado : inventarioDeLicuados) {
                                System.out.println(inventarioDeLicuado);
                            }

                        }//FIN del case 5
                        case 6 -> {
                            System.out.println("SALIENDO....");
                            salir = true;
                        }//
                        default -> {
                            System.out.println("Opcion no existe");
                        }
                    }//FIN switch casa de frutas 

                } while (!salir);
                soyElMenu(inventarioDeFrutas, inventarioDeLicuados);
            }//FIN del case 1
            case 2 -> {
                System.out.println("======GRAFICADOR=======");
                ArrayList<Categoria> categorias = new ArrayList<>();
                boolean salir = false;
                int eleccion = 0;
                do {
                    System.out.println("1. Crear Categoria");
                    System.out.println("2. Eliminar Categoria");
                    System.out.println("3. Aumentar Categoria");
                    System.out.println("4. Graficar");
                    System.out.println("5. Salir");
                    System.out.println();

                    System.out.print("Escoja la opcion que desee: ");
                    eleccion = entrada.nextInt();
                    entrada.nextLine();

                    switch (eleccion) {

                        case 1 -> {
                            Categoria categoria = new Categoria();
                            System.out.print("Ingrese el nombre: ");
                            categoria.setNombre(entrada.nextLine().charAt(0));
                            categorias.add(categoria);

                        }//FIN del case 1;
                        case 2 -> {

                            if (categorias.isEmpty()) {
                                System.out.println("No hay nada para eliminar ");
                            } else {
                                for (int indice = 0; indice < categorias.size(); indice++) {

                                    System.out.println("No. " + indice + " Categoria " + categorias.get(indice).getNombre());
                                }//FIN del for 
                                System.out.println("Ingrese la Categoria que quiere eliminar: ");
                                int indice = 0;
                                indice = entrada.nextInt();

                                if (indice > categorias.size()) {
                                    categorias.remove(indice);
                                    System.out.println("Categoria eliminada ");
                                } else {
                                    System.out.println("Ese indice no existe");
                                }//FIN if else valida que el indice este adentro

                            }//FIN if else revisa si el ArrayList esta vacio

                        }//FIN de case 2 
                        case 3 -> {
                            for (int indice = 0; indice < categorias.size(); indice++) {
                                categorias.get(indice).setValor(categorias.get(indice).getValor() + 1);
                            }
                            System.out.println("Se aumento la Categoria ");
                        }//FIN del case 3 

                        case 4 -> {
                            for (int indice = 0; indice < categorias.size(); indice++) {
                                System.out.println("Categoria "+categorias.get(indice).getNombre());
                                for (int FOURLOKO = 0; FOURLOKO < categorias.get(indice).getValor(); FOURLOKO++) {
                                    System.out.print("*");

                                }
                                System.out.println();
                                
                            }

                        }//FIN del case 4 

                    }//FIN del switch
                } while (!salir);

                soyElMenu(inventarioDeFrutas, inventarioDeLicuados);
            }//FIN del case 2
            case 3 -> {
                System.out.println("CERRANDO PROGRAMA.....");
                return;
            }
        }//FIN del switch general
    }//FIN metodo menu 

}//FIN de la clase 
