package mx.edu.uttt.ejercicios;


//Utilizando arreglos (vectores) almacenae productos, que contienen nombre, stock y precio.
//Se debe calcular el importe, cada uno de los productos deben solicitar el numero de productos a almacenar
//Orientado a objetos

public class Producto {
    private String nombre;
    private double precio;
    private int existencia;

    public Producto() {
        this.nombre = "Sin nombre";
        this.precio = 0.0;
        this.existencia = 0;
    }

    public Producto(String nombre, int precio, int existencia) {
        this.setNombre(nombre);
        this.setPrecio(precio);
        this.setExistencia(existencia);
    }

    //metodos get and set

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre.toUpperCase();
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        if(precio > 0){
            this.precio = precio;
        }
    }

    public int getExistencia() {
        return this.existencia;
    }

    public void setExistencia(int existencia) {
        if(existencia >= 0){
            this.existencia = existencia;
        }
    }

    @Override
    public String toString() {
        return "Nombre del Producto: " + this.nombre +
                "\nPrecio del Producto: " + this.precio +
                "\nExistencia del Producto: " + this.existencia;
    }
}
