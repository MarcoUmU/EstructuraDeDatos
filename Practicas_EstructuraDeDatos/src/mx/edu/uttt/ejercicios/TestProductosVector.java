package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestProductosVector {
    public static void main(String[] args) {
        Iniciar();
    }

    public static void Iniciar(){
        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de productos"));
        ProductosVector pv = new ProductosVector(tamaño);

        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menu());

            switch (opcion) {
                case "1":
                    if (!pv.EstaLleno())
                        pv.LlenarArreglo(llenarProductos());
                    else
                        JOptionPane.showMessageDialog(null, "El vector esta lleno");
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, pv.imprimir());
                    break;
                case "3":
                    String nombreEliminar = JOptionPane.showInputDialog("Ingrese el nombre del producto a Eliminar: ");
                    boolean eliminado = pv.eliminarProducto(nombreEliminar);
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, pv.imprimir());
                    String nombreModificar = JOptionPane.showInputDialog("Ingrese el nombre del producto a Modificar: ");
                    pv.modificarProducto(nombreModificar);
                    break;
                case "5":
                    String nombreBuscar  = JOptionPane.showInputDialog("Ingrese el nombre del producto a Buscar: ");
                    int buscado = pv.buscarProducto(nombreBuscar);
                    break;
                case "6":
                    sentinel = false;
                    JOptionPane.showMessageDialog(null, "Gracias por todo");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }
        } while (sentinel);

    }


    public static String menu(){
        return "Menu principal \n " +
                "1) Agregar Producto\n" +
                "2) Imprimir Productos\n" +
                "3) Eliminar Producto\n" +
                "4) Modificar Producto\n" +
                "5) Buscar\n" +
                "6) Salir\n" +
                "Elegir Opcion: ";
    }

    public static Producto llenarProductos(){

        //Se crea el objeto de producto
        Producto producto = new Producto();

        //SOlicitar los valores de variables de instancia

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto");
        producto.setNombre(nombre); //Se asignan los valores a las vriables de instaancia

        double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del producto"));
        producto.setPrecio(precio); //Se asignan los valores a las vriables de instaancia

        int existencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el existencia del producto"));
        producto.setExistencia(existencia); //Se asignan los valores a las vriables de instaancia

        return producto;
    }


}
