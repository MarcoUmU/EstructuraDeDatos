package mx.edu.uttt.poo;

import javax.swing.JOptionPane;

public class TestAlumno {
    public static void main(String[] args) {
        Alumno a1 = new Alumno();

        String nombre = "" , colorPiel = "";
        int edad = 0;
        char sexo= '\0';

        nombre = JOptionPane.showInputDialog("Introduce el nombre");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Introduce el edad"));
        sexo = JOptionPane.showInputDialog("Introduce el sexo h/m").charAt(0);
        colorPiel = JOptionPane.showInputDialog("Introduce el color piel [Blanco, Negro]");

        a1.setNombre(nombre);
        a1.setEdad(edad);
        a1.setSexo(sexo);
        a1.setColorPiel(colorPiel);

        String salida = "Resultados: \n" + "Nombre: " + a1.getNombre() +
                "\nEdad: " + a1.getEdad() +
                "\nSexo: " + a1.getSexo() +
                "\nColor piel: " + a1.getColorPiel();

        JOptionPane.showMessageDialog(null, salida);

        JOptionPane.showInputDialog(null, "Resultados\n" + a1);

    }
}