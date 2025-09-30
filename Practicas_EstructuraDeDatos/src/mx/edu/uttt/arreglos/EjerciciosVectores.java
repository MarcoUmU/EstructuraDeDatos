package mx.edu.uttt.arreglos;

import mx.edu.uttt.poo.Alumno;

public class EjerciciosVectores {
    public static void main(String[] args) {
        //Declaracion vectores

        int v1[];
        double v2[], v3[];
        boolean v4[];
        char [] v5;
        String v6[];
        //Alumno v7[];

        //Crear al vector en memoria

        v1 = new int[4];
        v2 = new double[3];
        v3 = new double[3];
        v4 = new boolean[4];
        v5 = new char[5];
        v6 = new String[4];
        Alumno v7[] = new Alumno[3];

        double [] v8 = {3,2,8,5,8,9,7};

        int tamaño = v1.length;
        System.out.println(tamaño);

        //Imprimir valor de un arreglo

        try{
            System.out.println(v3[2]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("El arreglo se desbordó");
        }

        System.out.println(esTamaño(v1));

    } //Cierra el main

    public static int esTamaño(int [] vector){
        return vector.length;
    }

    public static void imprimir(int [] vector){
        for (int i = 0; i < vector.length; i++) {
            System.out.print(" | " + vector[i] + " | ");
        }

        System.out.println();
        int i = 0;

        do {
            System.out.print(" | " + vector[i] + " | ");
            i++;
        } while (i < vector.length);

        System.out.println();


        i = 0;
        while (i < vector.length) {
            System.out.print(" | " + vector[i] + " | ");
            i++;
        }

        System.out.println();

        for (int valor: vector) {  //Mejor para imprimir
            System.out.print(" | " + valor + " | ");
        }
    }
} //cierra la clase

//Un metodo estatico solo puede invocar un metodo estáctico, no puede invocar metodos no estáticos
