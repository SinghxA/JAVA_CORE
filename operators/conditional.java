package operators;

public class conditional {

    public static void main(String[] args) {

        // int age = 2 ;

        // if (age >= 18){
        // System.out.println("ALLOW");
        // }
        // else{
        // System.out.println("NOT ALLOWED");
        // }

        int marks = 65;
        // marks >= 90 A
        // marks >= 75 B
        // marks >= 60 C
        // D

        if (marks >= 90 && marks <= 100) {
            System.out.println("A GRADE");
        } else if (marks >= 75 && marks <= 89) {
            System.out.println("B GRADE");
        } else if (marks >= 60 && marks <= 74) {
            System.out.println("C GRADE");
        } else {
            System.out.println("D GRADE");
        }

        // SWITCH CONDITION

        int day = 5;

        switch (day) {
            case 1: {
                System.out.println("MONDAY");
                break;
            }
            case 2: {
                System.out.println("TUESDAY");
                break;
            }
            case 3: {
                System.out.println("WEDNESDAY");
                break;
            }
            case 4: {
                System.out.println("THURSDAY");
                break;

            }
            case 5: {
                System.out.println("FRIDAY");
                break;
            }
            case 6: {
                System.out.println("SATURDAY");
                break;
            }
            default: {
                System.out.println("sunday");
            }

        }

    }
}
