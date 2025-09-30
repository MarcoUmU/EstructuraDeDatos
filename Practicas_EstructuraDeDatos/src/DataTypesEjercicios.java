public class DataTypesEjercicios {
    public static void main(String[] args) {

        String name = "Marco";
        int age = 19;
        double height = 1.59;
        boolean toProgram = true;
        final String email = "marcoantoniojime0@gmail.com";
        char initial = 'M';

        String locality = "Tepeji";
        System.out.println(locality);
        locality = "Tepeji del Río";
        System.out.println(locality);

        int a = 2;
        int b = 3;

        System.out.println(a +b);

        System.out.println(((Object)a).getClass().getSimpleName());
        System.out.println(((Object)b).getClass().getSimpleName()); //Se debe crear a objeto el dato para conocer su tipo

        String food;

        food = "Pizza";
        System.out.println(food);

    }
}
