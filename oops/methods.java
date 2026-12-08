package oops;

public class methods {

    public static void main(String[] args) {

        int [] a = {3,4,5,6,66};
        int r = sumOfArray(a);
        System.out.println(r);


        String pow = "SAlman Khan Superstar" ;
        System.out.println(upperFun(pow));


        int q = 32;
        int h = 12;
        System.out.println(sum(q, h));


        
        int y =88;
        System.out.println(sum(q,h,y));


         }

 //////////////////////////////////////////////////////       // 
      
        public static int sumOfArray(int[] arr){

            int res = 0 ;
            for (int i : arr) {
                res +=i;
            }
            return res;

        }


        private  static String upperFun(String str){
            return  str.trim().toUpperCase();
        }

   
        private static int  sum (int a , int b){

            return  a+b;

        }


        private static int  sum (int a , int b , int c){

            return  a+b+c;

        }






}
