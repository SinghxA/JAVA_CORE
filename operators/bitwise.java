package operators;

public class bitwise {
    public static void main(String[] args) {

        // Computer stores data in binary.
        // int a = 4;
        // System.out.println(Integer.toBinaryString(a));

        // operands . > byte short int long

        // and &
        // or |

        // xor ^

        // not ~

        // left shift <<
        // right shift >>
        // unsigned right shift >>>

        // int c = 5 & 4 ;
        // System.out.println(c);

        // int d = 5 | 4 ;
        // System.out.println(d);

        // int r = 5 ^ 4 ;
        // System.out.println(r);

        // int a = 5 ;
        // System.out.println(Integer.toBinaryString(a));

        // int c = ~a;
        // System.out.println(c);
        // System.out.println(Integer.toBinaryString(c));

        // LEFT SHIFT
        // a << n = a × 2ⁿ

        // int a = 5 ;
        // System.out.println(Integer.toBinaryString(a));

        // int c = a << 1;
        // System.out.println(c);
        // System.out.println(Integer.toBinaryString(c));

        // Right shift

        // a >> n = floor(a / 2ⁿ)

        int a = 5;
        System.out.println(Integer.toBinaryString(a));

        int c = a >> 1;
        System.out.println(c);
        System.out.println(Integer.toBinaryString(c));

        // unsigned shift
        // 3. Unsigned right shift >>>

        // Formula:

        // Positive a ke liye: same as >>, yaani a / 2ⁿ
        // Negative a ke liye (int): (a + 2³²) / 2ⁿ, floor ke saath

        int p = 5;
        System.out.println(Integer.toBinaryString(p));

        int k = p >>> 1;
        System.out.println(k);
        System.out.println(Integer.toBinaryString(k));

    }
}
