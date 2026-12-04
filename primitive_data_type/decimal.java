package primitive_data_type;

public class decimal {
    public static void main(String[] args) {

        float mysalary = 1067676676668787676700.9378478353f;

// We have to add `f` for float because if we don't add `f`, it will know this by `double`. 
// Float: there are 7 digits of precision. Point ke baad ki thing hai. 

        double yoursalray = 10006767878676767667676760.65475433684;

// In `double`, around 15 digit of precision. point ke baad ka thing 

        System.out.println(mysalary);

        System.out.println(yoursalray);

      
// //////////////////////////////////////////////////////////////////////////


System.out.println("\n\n");


System.out.println(Float.MIN_VALUE);
System.out.println(Float.MAX_VALUE);
       
System.out.println("\n");
        

System.out.println(Double.MIN_VALUE);
System.out.println(Double.MAX_VALUE);


 
    }
}
