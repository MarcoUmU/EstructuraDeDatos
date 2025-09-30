package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestPromediosVector {
    public static void main(String[] args) {
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog(null, "Inserte el numero de calificaciones: "));
        PromediosVector pv = new PromediosVector(tamanio);

        int opcion = 0;
        boolean sentinel = true;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu()));
            switch (opcion) {
                case 1:
                    if (!pv.estaLleno()){
                        pv.llenarVector(Llenar());
                    }
                    else {
                        JOptionPane.showMessageDialog(null, "Lleno");
                    }
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, pv.imprimirVector());
                    break;
                case 3:
                   JOptionPane.showMessageDialog( null, pv.promedio());
                   break;
                case 4:
                    JOptionPane.showMessageDialog(null, pv.cuantosMayores());
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, pv.cualesMayores());
                    break;
                case 6:
                    sentinel = false;
                    JOptionPane.showMessageDialog(null, "Cachetes hijo de perra");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion no valida");
            }

        } while (sentinel);


    }

    public static String menu(){
        return "Menu principal \n " +
                "1) Agregar calificaciones\n" +
                "2) Imprimir calificaciones\n" +
                "3) Promedio\n" +
                "4) Mayores al promedio \n" +
                "5) Cuales mayores al promedio \n" +
                "6) Salir\n" +
                "Elegir Opcion: ";
    }

    public static Promedio Llenar(){
        Promedio promedio = new Promedio();

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del alumno: ");
        promedio.setNombre(nombre);

        double numero = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la calificacion: "));
        promedio.setNumero(numero);

        return promedio;
    }
}
