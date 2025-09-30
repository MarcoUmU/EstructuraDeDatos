package mx.edu.uttt.arreglos;

import mx.edu.uttt.poo.Alumno;

import javax.swing.*;

public class AlumnoVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int tamaño = 0;

        tamaño = solicitarTamaño();
        Alumno [] alumnos = new Alumno[tamaño];
        menu(alumnos);
    }

    public static void menu(Alumno [] alumnos){
        boolean sentinel = true;
        String menu = " ==== Menu ==== \n" +
        "1) Llenar vector \n" +
        "2) Imprimir vector \n" +
        "3) Salir \n " +
        "Elegir una opcion: ", opcion = "";

        do {
            opcion = JOptionPane.showInputDialog(menu);
            switch (opcion) {
                case "1":
                    llenarAlumnos(alumnos);
                    break;
                case "2":
                    imprimir(alumnos);
                    break;
                case "3":
                    sentinel = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }
        }while (sentinel);
    }

    public static int solicitarTamaño(){
        return Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de alumnos"));
    }

    public static void llenarAlumnos(Alumno [] alumnos){
        for (int i = 0; i < alumnos.length; i++){
            Alumno a1 = new Alumno();
            a1.setNombre(JOptionPane.showInputDialog("INtroduce el nombre del alumno"));
            a1.setSexo(JOptionPane.showInputDialog("Introduce el sexo").charAt(0));
            a1.setEdad(Integer.parseInt(JOptionPane.showInputDialog("Introduce edad del alumno")));
            a1.setColorPiel(JOptionPane.showInputDialog("Introduce el color piel"));

            alumnos[i] = a1;
        }
    }

    public static void imprimir(Alumno [] alumnos){

        if(alumnos[0] != null){
            String salida = "Datos de los alumnos\n";
            for(Alumno alumno: alumnos){
                salida += "Nombre: " + alumno.getNombre() + "\n" +
                        "Sexo: " + alumno.getSexo() + "\n" +
                        "Edad: " + alumno.getEdad() + "\n" +
                        "Color piel: " + alumno.getColorPiel();
            }

            System.out.println(salida);
            return; //Evitamos el else y sale, como un break
        }

        JOptionPane.showMessageDialog(null, "Alumno no encontrado");

    }

    public static void imprimir2(Alumno [] alumnos){
        String salida = "Datos de los alumnos\n";
        for(Alumno alumno: alumnos){
            salida += alumno.toString() + "\n";
        }
    }

}
