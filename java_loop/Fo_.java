package java_loop;

public class Fo_ {
    public static void main(String[] args) {

        for (int i = 0; i <= 25; i++) {
            if (i==12){
                continue;
            }
            System.out.println(i+"BABY");
        }

        for (int i = 1; i <= 10000000; i = i * 10) {
            System.out.println(i);
        }

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
