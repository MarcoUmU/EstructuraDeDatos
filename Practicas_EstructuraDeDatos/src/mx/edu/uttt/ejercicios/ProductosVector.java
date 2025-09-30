package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class ProductosVector {
    private final int tamano = 2;
    private Producto productos[];

    public ProductosVector() {
        this.productos = new Producto[this.tamano];
    }

    public ProductosVector(int tamano) {
        if (tamano <= 0)
            this.productos = new Producto[this.tamano];
        else
            this.productos = new Producto[tamano];
    }

    public boolean EstaLleno(){
        boolean lleno = true;
        for(Producto producto: this.productos){
            if(producto == null){
                lleno = false;
                break;
            }
        }
        return lleno;
    }

    private int BuscarPosicion(){
        int posicion = 0;
        for(int i=0; i<this.productos.length; i++){
            if (this.productos[i] == null){
                posicion = i;
                break;
            }
        }
        return posicion;
    }

    public void LlenarArreglo(Producto producto) {

            this.productos[BuscarPosicion()] = producto;

    }

    public String imprimir(){
        String salida = "Lista de tus productos: \n";
        for (int i = 0; i<this.productos.length; i++){
            if (this.productos[i] != null){
                salida+= this.productos[i].toString() + "\n Importe: " +
                        productos[i].getPrecio() *
                                productos[i].getExistencia() + "\n";
            }
        }
        return salida;
    }

    //ELIMINAR EL PRODUCTO POR NOMBRE
    public boolean eliminarProducto(String nombreEliminar) {
        for (int i = 0; i < this.productos.length; i++){
            if(this.productos[i] != null && this.productos[i].getNombre().equals(nombreEliminar.toUpperCase())){
                this.productos[i] = null;
                JOptionPane.showMessageDialog(null, "El producto " + nombreEliminar + " se eliminó");
                return true;
            }
        }
        JOptionPane.showMessageDialog(null, "No existe el producto con el nombre: " + nombreEliminar);
        return false;
    }


    //BUSCAR PRODUCTO POR NOMBRE
    public int buscarProducto(String nombre) {
        for (int i = 0; i < this.productos.length; i++){
            if(this.productos[i] != null && this.productos[i].getNombre().equals(nombre.toUpperCase())){
                JOptionPane.showMessageDialog(null, "Tu producto: \n" + this.productos[i].toString());
                return i;
            }
        }
        JOptionPane.showMessageDialog(null, "No existe el producto con el nombre: " + nombre);
        return -1;
    }

    //MODIFICAR PRODUCTO POR NOMBRE
    public boolean modificarProducto(String nombre) {
        int posicion = buscarProducto(nombre);

        if (posicion != -1) {
            String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre del producto: ");
            double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el nuevo precio del producto: "));
            int nuevoExistencia =  Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nueva cantidad del producto: "));

            this.productos[posicion].setNombre(nuevoNombre);
            this.productos[posicion].setPrecio(nuevoPrecio);
            this.productos[posicion].setExistencia(nuevoExistencia);

            JOptionPane.showMessageDialog(null, "Tu producto ha sido modificado con exito");

            return true;
        }

        JOptionPane.showMessageDialog(null, "No se pudo modificar el producto");
        return false;
    }






}
