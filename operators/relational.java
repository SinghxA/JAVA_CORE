package operators;

public class relational {
    public static void main(String[] args) {
        
        int a = 1;
        int b = 2 ;
        boolean res = b > a ;
        System.out.println(res);

        boolean c =  a ==b ;
        System.out.println(c);

        char p = 'k';
        char o = 'l';
        System.out.println('k'+0);
        System.out.println('l'+0);
        System.out.println(p>o);

        String joko = "lily";
        String koko = "lily";
        String haka = new String("lily");
        System.out.println( joko == koko);  
        // We are taking the reference because both have the same. 
            

        System.out.println(haka==koko);


        
    }
    
}
