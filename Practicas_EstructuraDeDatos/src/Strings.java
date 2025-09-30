public class Strings {
    public static void main(String[] args) {

        //Cadenas de texto

        String name = "Marco";
        var surname = new String("Antonio");

        //Concatenacion
        System.out.println(name + " " + surname);

        //Longitud length()
        System.out.println(name.length());

        //obtener caracter charAt()
        System.out.println(name.charAt(4));

        //obtener el ultimo
        System.out.println(name.charAt(name.length()-1));

        //Subcadena (Pedacito del string)
        System.out.println(name.substring(1));
        System.out.println(name.substring(1,4));

       // toUpperCase / toLowerCase (Mayusculas y Minusculas)

        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        //contains (Comprobar si contiene)

        System.out.println("Hola Java".contains("Hola"));
        System.out.println("Hola Java".contains("Papu"));

        // equals (Comparacion)

        System.out.println(name == "Marco");
        System.out.println(name.equals("Marco")); //Buena practicva usar equals para cadenas en lugar de ==
        System.out.println(name.equalsIgnoreCase("MArco")); //ingora si son mayusculas o minusculas

        // trim and replace
        //TRIM sirve para limpiar espacios al final y al inicio
        System.out.println(" Hola hijo de perra ".trim());

        //REPLACE  remplaza el dato que demos por el nuevo
        System.out.println(" Hola hijo de perra ".replace("a","-"));

       // Format
        // %s para strings   %d para enteros  %f para decimales
        int age = 66;
        System.out.println(String.format("Soy %s y tengo %d años", name, age));
    }
}
