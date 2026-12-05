package string;

public class methods {

    public static void main(String[] args) {

        // //////////////////////////////////////////////////////////

        // String name = "SUXIJI koxji" ;

        // int len = name.length();
        // System.out.println(len);

        // char p = name.charAt(4);
        // System.out.println(p);

        // String name2 = "SUXIJI KOXJi" ;

        // System.out.println(name.equals(name2));

        // System.out.println(name.equalsIgnoreCase(name2));

        ///////////////////////////////////////////////////////////////

        // String str1 = "remote" ;
        // String str2 = "Televison" ;

        // int y = str1.compareTo(str2) ;
        // System.out.println(y);

        // compareTo() do strings ko dictionary order (lexicographic) me compare karta
        // hai

        // "remote".compareTo("Televison")
        // Index 0 pe compare: 'r' vs 'T'
        // ASCII values: 'r' = 114, 'T' = 84
        // Mismatch mil gaya, to ruk gaye: 114 - 84 = 30

        // //////////////////////////////////////////////////////////////

        // SLICING == SUBSET

        String name = " Amae desouza";

        String slice = name.substring(0, 7);
        System.out.println(slice);
        // String is immutable. We can't change, but we can return them by using a
        // method which is a new string,
        // not that which is already present.

        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name.trim());

        String newst = name.replace("desouza", "SOUTHKOREAURF");
        System.out.println(newst);

        System.out.println(name.contains("desouza"));

        System.out.println(name.startsWith("Am"));

        System.out.println(name.endsWith("za"));

        System.out.println(name.isEmpty());

        System.out.println(name.indexOf("s"));

        System.out.println(name.lastIndexOf("d"));

        System.out.println(name.subSequence(2, 9));

    }

}
