package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class SumarVectores {
    private int tamano;
    private Sumar vectorSumar1[];
    private Sumar vectorSumar2[];
    private Sumar vectorSumar3[];

    public SumarVectores(){
        this.tamano = 2;
        this.vectorSumar1 = new Sumar[this.tamano];
        this.vectorSumar2 = new Sumar[this.tamano];
        this.vectorSumar3 = new Sumar[this.tamano];
    }

    public SumarVectores(int tamano){
        if(tamano <= 0){
            this.tamano = 2;
        } else {
            this.tamano = tamano;
        }
        this.vectorSumar1 = new Sumar[this.tamano];
        this.vectorSumar2 = new Sumar[this.tamano];
        this.vectorSumar3 = new Sumar[this.tamano];
    }

    public void llenarVector1(){
        for (int i = 0; i < this.tamano; i++) {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el numero " + (i+1) + " de tu vector 1" ));
            vectorSumar1[i] = new Sumar();
            vectorSumar1[i].setNumero(numero);
        }
    }

    public void llenarVector2(){
        for (int i = 0; i < this.tamano; i++) {
            int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el numero " + (i+1) + " de tu vector 2" ));
            vectorSumar2[i] = new Sumar();
            vectorSumar2[i].setNumero(numero);
        }
    }

    public void sumarYLlenarVector3(){
        for (int i = 0; i < this.tamano; i++) {
            vectorSumar3[i] = new Sumar();
            vectorSumar3[i].setNumero(vectorSumar1[i].getNumero() + vectorSumar2[i].getNumero());
        }
    }

    public void mostrarVector3(){
        String resultado = "";
        for (int i = 0; i < this.tamano; i++) {
            resultado += vectorSumar3[i].getNumero() + " | ";
        }
        JOptionPane.showMessageDialog(null, "Tu vector sumado es:   " + resultado);
    }

}
