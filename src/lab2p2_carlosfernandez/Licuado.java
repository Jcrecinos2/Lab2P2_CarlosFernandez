/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab2p2_carlosfernandez;

/**
 *
 * @author cdfer
 */
public class Licuado {

    private double gramos;
    private double precio;

    public double getGramos() {
        return gramos;
    }

    public void setGramos(double gramos) {
        this.gramos = gramos;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Licuado(double gramos, double precio) {
        this.gramos = gramos;
        this.precio = precio;
    }

    public Licuado() {
        this.gramos = 0;
        this.precio = 0;

    }

    @Override
    public String toString() {
        return gramos + "   " + precio;
    }

}
