public class ConditionalsExercises {
    public static void main(String[] args) {
        //Condicionales

        int age = 19;

        if (age >= 18){
            System.out.println("You can vote");
        } else {
            System.out.println("You can't vote");
        }

        int number1 = 5;
        int number2 = 5;

        if (number1 == number2){
            System.out.println("The number one is equal to the number two");
        } else if (number1 > number2) {
            System.out.println("The number one is greater than the number two");
        } else {
            System.out.println("The number two is greater than the number one");
        }


        int number = -8;
        if (number < 0){
            System.out.println("The number is negative");
        } else if (number > 0){
            System.out.println("The number is positive");
        } else {
            System.out.println("The number is zero");
        }


        int number3 = 5;

        if (number3 % 2 == 0){
            System.out.println("The number is even");
        } else {
            System.out.println("The number is odd");
        }

    }
}
