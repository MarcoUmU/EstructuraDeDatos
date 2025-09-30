public class StringsExercise {
    public static void main(String[] args) {
        String name = "Marco";
        String adjective = "Es puto";
        System.out.println("Hola" + "Me llamo Marco");
        System.out.println(name + adjective);


        System.out.println(name.length());

        System.out.println(name.charAt(0) + " - " + name.charAt(name.length() - 1));

        System.out.println(name.toUpperCase() + " - " + name.toLowerCase());

        System.out.println("Papulince".contains("lince"));

        String s1 = "Soy un alien";
        int i2 = 13;
        System.out.println(String.format("Hola, soy un demonio y %d", i2));

        System.out.println(" Tengo mucho frío y sueño ".trim());

        System.out.println(" Tengo mucho frío y sueño ".replace(" ","-"));

        System.out.println(name.equals(adjective));

    }
}
