package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestSumarVectores {
    public static void main(String[] args) {
        int tamano = Integer.parseInt(JOptionPane.showInputDialog("Ingresa el tamaño de los vectores"));
        SumarVectores sv = new SumarVectores(tamano);

        sv.llenarVector1();

        sv.llenarVector2();

        sv.sumarYLlenarVector3();

        sv.mostrarVector3();

    }
}
