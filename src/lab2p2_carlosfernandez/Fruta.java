/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2p2_carlosfernandez;

/**
 *
 * @author cdfer
 */
public class Fruta {
    
   private String nombre;

    public Fruta(String nombre, double gramos) {
        this.nombre = nombre;
        this.gramos = gramos;
    }
   private double gramos;

    public double getGramos() {
        return gramos;
    }

    public void setGramos(double gramos) {
        this.gramos = gramos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
   
    
}
