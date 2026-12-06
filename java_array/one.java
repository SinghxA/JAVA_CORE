package java_array;

public class one {
    public static void main(String[] args) {

        // int[] nums = new int[12];
        // jab hum `new` karke store karte hain, to wo `heap` mein store hota hai.
        // But iska starting address wo `nums` stack memory mein save hoga.
        // System.out.println(nums[0]);
        // for (int i = 0; i < nums.length; i++) {
        // System.out.println(nums[i]);
        // }
        // //////////////////////
        // for (int elem : nums) {
        // System.out.println(elem);
        // }

        // int arr [] = {1,5,8,9,58};
        // for (int elem : arr){
        // if (elem==58){
        // System.out.println(true);
        // }

        // // }

        // int[] arr = new int[5];
        // arr[0] = 3;
        // arr[1] = 6;
        // arr[2] = 8;
        // arr[3] = -61;
        // arr[4] = 91;
        // int result = 0;
        // int max = Integer.MIN_VALUE;
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] > result)
        //         max = arr[i];

        //     result = Math.max(max, result);

        // }

        // System.out.println(result);


//  TWO DIMENSIONAL
          
          int[][] arr = new int[3][3];


         int[][] nums = {
                   {1,2,3},
                   {6,8,9},
                   {3,9,0}
         };

        //  System.out.println(nums[1][2]);
// nums[1] means index 1

        
          for (int i = 0 ; i< nums.length ; i++){
            for (int j = 0 ; j<nums.length ; j++){
                System.out.print(nums[i][j] + " ");
            }
            System.err.println();
          }


           char hrr [][] = new char[3][2];
           hrr[0][0] = 'a' ;
           hrr[0][1] = 'b' ;
           hrr[1][0] = 'c' ;
           hrr[1][1] = 'd' ;
           hrr[2][0] = 'e' ;
           hrr[2][1] = 'f' ;

           for(int i = 0 ; i<hrr.length ; i++){
            for (int j = 0 ; j < hrr[i].length ; j++){
                System.out.print(hrr[i][j] + " ");

            }
            System.out.println();
           }








    }

}
