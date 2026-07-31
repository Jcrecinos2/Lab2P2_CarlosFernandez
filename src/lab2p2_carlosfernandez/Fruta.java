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
    private double gramos;

    public Fruta(String nombre, double gramos) {
        this.nombre = nombre;
        this.gramos = gramos;
    }
    
    public Fruta(){
        this.nombre="Indefinido";
        this.gramos=0;
        
    }
    

    public double getGramos() {
        return gramos;
    }

    public void setGramos(double gramos) {

        if (gramos >= 100 && gramos <= 300) {
            this.gramos = gramos;
        }else{
            System.out.println("ERROR: El peso de la fruta debe de estar entre 100 y 300 gramos");
        }

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public boolean Valido(){
        return !(gramos==0);
    }
    
    @Override
    public String toString(){
        return nombre+"   "+gramos;
    }

}
