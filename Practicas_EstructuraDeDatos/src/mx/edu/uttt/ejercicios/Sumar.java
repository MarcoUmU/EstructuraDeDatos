package mx.edu.uttt.ejercicios;
//REALIZAR UN PROGRAMA QUE REALICE LA SUMA DEL ELEMENTO 1 DEL VECTOR A, CON EL ELEMENTO 1 DEL VECTOR B
// Y ASI HASTA N, ALMACENAR EL RESULTADO EN EL VECTOR C Y DEBEMOS IMPRIMIRLO
public class Sumar {
    //Declarar atributos
    private double numero;

    //Constructores
    public Sumar() {
    }

    public Sumar(double numero) {
        this.numero = numero;
    }

    //Getter and Setter
    public double getNumero() {
        return numero;
    }

    public void setNumero(double numero) {
        this.numero = numero;
    }

    //toString
    @Override
    public String toString() {
        return "Numero: " + this.numero;
    }
}
