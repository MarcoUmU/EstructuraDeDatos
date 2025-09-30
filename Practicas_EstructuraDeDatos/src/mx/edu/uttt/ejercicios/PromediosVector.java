package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class PromediosVector {
    private int tamano = 2;
    private Promedio promedio[];
    
    public PromediosVector() {
        this.tamano = 2;
        this.promedio = new Promedio[this.tamano];
    }

    public PromediosVector(int tamano) {
        if (tamano <= 0){
            this.tamano = 2;
        } else {
            this.tamano =  tamano;
        }
        this.promedio = new Promedio[this.tamano];
    }

    public int buscarIndice(){
        for(int i=0; i<this.tamano; i++){
            if(this.promedio[i] == null){
                return i;
            }
        }
        return -1;
    }

    public boolean estaLleno(){
        for (int i = 0; i < this.tamano; i++) {
            if (this.promedio[i] == null){
               return false;
            }
        }
        return true;
    }

    public void llenarVector(Promedio promedio){
        this.promedio[buscarIndice()] = promedio;
    }

    public String imprimirVector(){
        String imprimir = "Tus calificaciones: \n";
        for(int i=0; i<this.tamano; i++){
            if(this.promedio[i] != null){
                imprimir += this.promedio[i].toString()+"\n";
            }
        }
        return imprimir;
    }

    public double promedio(){
        double Elpromedio = 0.0;
        int contador = 0;
        double resultado = 0.0;
        for (int i = 0; i < this.tamano; i++){
            if(this.promedio[i] != null){
                Elpromedio += this.promedio[i].getNumero();
                contador++;
            }
        }
        return resultado = Elpromedio/contador;
    }

    public int cuantosMayores(){
        int contador = 0;
        double promedio = promedio();
        for (int i = 0; i < this.tamano; i++){
            if(this.promedio[i] != null &&  this.promedio[i].getNumero() > promedio ){
                contador++;
            }
        }
        return contador;
    }

    public String cualesMayores(){
        String contador = "";
        double promedio = promedio();
        for (int i = 0; i < this.tamano; i++){
            if(this.promedio[i] != null &&  this.promedio[i].getNumero() > promedio ){
                contador += this.promedio[i].toString();
            }
        }
        return contador;
    }


}
