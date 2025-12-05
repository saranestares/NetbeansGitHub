/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circulo;

/**
 *
 * @author 6DAWT
 */
public class Circulo {

     private double centroX;
    private double centroY;
    private double radio;

    public Circulo(double x, double y, double r) {
        centroX = x;
        centroY = y;
        radio = r;
    }

    public double getCentroX() {
        return centroX;
    }

    public double getPerimetro() {
        return 2 * Math.PI * radio;
    }

    public void mueve(double despX, double despY) {
        centroX = centroX + despX;
        centroY = centroY + despY;
    }
    
}
