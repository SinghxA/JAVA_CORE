package operators;

public class arith {

    public static void main(String[] args) {

        // int yourSalary = 56000;
        // int mySalary = 60000;

        // int total = yourSalary + mySalary ;
        // int diff = mySalary - yourSalary ;
        // int totalYourSalary = yourSalary * 12 ;
        // int perSection = yourSalary / 5 ;

        // System.out.println(total);
        // System.out.println(diff);
        // System.out.println(totalYourSalary);
        // System.out.println(perSection);

        // int b = 5 ;
        // int c = 2;
        // System.out.println(b%c);

        // ///////////////////////////////////////////////////////////

        // int a = 5 ;
        // double b = 10.8;
        // double y = a + b ;
        // System.out.println(y);

        // float a = 12.4f;
        // long b = 23456;
        // // Float can store a larger value because it has scientific notation.If a
        // long is very long, then float can miss some precision.
        // float v = a+b;

        // System.out.println(v);

        // Any number in JAVA is treated as `int`.
        // long * int = long

        // DIVISON
        // int Divided by `int`, comes `int`.

        // int a = 10 ;
        // int b = 3 ;
        // int c = a / b;
        // System.out.println(c);

        // double aa = 10 ;
        // int bb = 3 ;
        // double cc = aa / bb;
        // System.out.println(cc);

        // int a = 2;
        // int b = a-2;
        // int c = a/b;
        // System.out.println(c);

        // ///////////////////////////////////////////////////////

        // // PRECEDENCE

        // int result = 5 + 7 * 2;
        // System.out.println(result);

        // int result2 = (5 + 7) * 2;
        // // because of bracket, these happen first.
        // System.out.println(result2);

        // int result = 20 / 10 * 4 + 8 ;
        // System.out.println(result);

        // int a = 10 ;

        // a+=12;
        // System.out.println(a);

        // int g = 66 ;
        // g*=88;
        // System.out.println(g);



        // byte a = 10 ;
        // a = (byte) (a + 5 );
        // //A ka type `byte` hai, but yahan hum log `5` as an integer de rahe hain, to
        // yeh error dega. Isliye hum isko `byte` mein convert kar denge.
        // System.out.println(a );



        // byte a = 10 ;
        // a+=3;
        // // Here, we can see that there is no error because it is doing it implicitly,
        // automatically in that compound assignmnet operator.
        // System.out.println(a);

// int a = 1 ;
// a++; POST 
// post mein pehli value use hoti hai, uske baad badhti hai. 
// System.out.println(a);

// int b = 1 ;
// b--;
// System.out.println(b);




int a = 99 ;
++a;
// PRE : pehle increment, phir use.    
System.out.println(a);

int b = 99 ;
--b;
System.out.println(b);


// Multiply aur division ki precedence same hoti hai, to isliye hum usmein left to right chalenge. 









    }

}
