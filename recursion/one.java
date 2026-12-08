package recursion;

public class one {
    
    public  static  int factorial (int n){
        // 5!= 5 4!
        if (n == 0 || n==1){ //base case
            return 1 ;
        }
        return  n * factorial(n-1);
    }
// ///////
    public static int sumOfN(int n){

        // 5+4+3+2+1
        if ( n == 1) {
           return 1; 
        }
        return n + sumOfN(n-1);
    }

// ///////////


    public static void main(String[] args) {
        System.out.println(factorial(7));

        System.out.println(sumOfN(6));
    }

}
