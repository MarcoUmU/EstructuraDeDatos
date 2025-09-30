package mx.edu.uttt.ejercicios;
//REALIZAR UN PROGRAMA QUE CALCULE EL PROMEDIO DE N VALORES ALMACENADOS EN UN VECTOR
//DETERMINAR CUNATOS SON MAYORES QUE EL PROMEDIO, IMPRIRMIR EL PROMEDIO
//EL NUMERO DE DATOS MAYORES QUE EL PROMEDIO, Y UNA LISTA DE VALORES MAYORES QUE EL PROMEDIO

public class Promedio {
    //Declaramos variables
    private String nombre;
    private double numero;

    //Declaramos los constructores

    public Promedio() {
        this.nombre = "";
        this.numero = 0;
    }

    public Promedio(String nombre, double numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    //metodos get and set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNumero() {
        return numero;
    }

    public void setNumero(double numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\n" +
                "Calificacion: " + numero + "\n";
    }
}


