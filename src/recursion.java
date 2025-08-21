//public class recursion {
//
//    Static int f = 0, s = 1;
//
//    public static void fib(int n) {
//        if (n == 0) {
//            return;
//            int t = f + s;
//            System.out.println(f);
//            f = s;
//            s = t;
//            fib(n - 1);
//        }
//
//        public static void main (String[] args){
//            int n = s;
//            fib(n);
//        }
//
//    }
//PRINT NUMBER 5 TO 1//


//public class recursion {
//    public static void printNum(int n){
//        if(n==0){
//            return;
//        }
//        System.out.println(n);
//        printNum(n-1);
 //   }

 //   public static void main(String[] args) {
 //       int n=5;
  //      printNum(n);
 //   }
//}

// PRINT NUMB 1 TO 5//
//public class recursion{
//    public static void printNum(int n){
//        if(n==6){
//            return;
//        }
//        System.out.println(n);
//        printNum(n+1);
//    }
//
//    public static void main(String[] args) {
//        int n=1;
//        printNum(n);
//    }
//}

//PRINT SUM OF n NATURAL NUMBER//
public class recursion {
    public static void printSum(int i, int n, int sum) {
        if (i == n) {
            sum += i;
            System.out.println(sum);
            return;
        }


        sum += i;
        printSum(i + 1, n, sum);
    }

    public static void main(String[] args) {
        printSum(1,5,0);
    }

}




