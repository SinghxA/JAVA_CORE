package primitive_data_type;

public class demo {
    public static void main(String[] args) {

        // 4 byte
        int a = 10;
        System.out.println(a);

        // 8 byte
        long b = a;
        System.out.println(b);

        // 4 bytes
        float c = a;
        System.out.println(c);

        // 8 bytes
        double d = a;
        System.out.println(d);

        // We can't store `float` in `int` because if we store that in `int`, there will
        // be some (wastage==loss) of things.

        // float f = 1.45f;
        // int j = f;

        // It doesn't automatically change the `float` into `int`, but for that, we have
        // to use type casting.

        float f = 1.45f;
        int j = (int) f;

        System.out.println(j);

        // //////////////////////////////////////////////////////////

        // (Widening conversion )(Automatic conversion or implicit cCONVERSION


        byte byteValue = 10; // 1 byte == 8 bits
        short shortValue = byteValue; // 2 bytes
        int intValue = shortValue; // 4 bytes
        long longValue = intValue; // Widening conversion from int to long
        float floatValue = longValue; // Widening conversion from long to float
        double doubleValue = floatValue; // 8 bytes -- (Widening conversion )(Automatic conversion or implicit
                                         // conversion )from float to double

        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);

        // /////////////////////////////////////////////////////////////////////////////////
 

        // narrowing conversion OR EXPLICIT CONVERSION



        double doubleeValue = 123.99;
        float floattValue = (float) doubleeValue; // double -> float
        long longgValue = (long) floattValue; // float -> long
        int inttValue = (int) longgValue; // long -> int

        System.out.println("double: " + doubleeValue);
        System.out.println("float: " + floattValue);
        System.out.println("long: " + longgValue);
        System.out.println("int: " + inttValue);

        // ////////////////////////////////////////////////////////////


        long kafe = Long.MAX_VALUE;
        System.out.println(kafe);

        // Can't store `long` into `int`. For that, you have to use explicit conversion. 
System.out.println("");
        int jijo = (int) kafe ;
        System.out.println(jijo);

// /////////////////////////////////////////////////////////////////////////////

System.out.println(Integer.toBinaryString(286593));



    }
}
