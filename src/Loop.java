import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        //       Scanner sc = new Scanner(System.in);
//        for(int i=1; i<=5; i++) {
//            System.out.println(i);
//        }
        //febonacci series


     /*   int n = sc.nextInt();
        int a = -1;
        int b = 1;
        for (int i=0; i<n; i++) {
            int c = a+b;
            System.out.println(c+" ");
            a=b;
            b=c; 0;
        }*/
        //   fectorial of a no

        //       int n = sc.nextInt();
//        int fact = 1;
        //       while (n>0) {
        //           fact = fact * n;
//
//            n--;
        //       }         System.out.println(fact);

     /*  for (char ch='a';ch<='z';ch++){
           System.out.println(ch);
        }
       for(int i=97; i<=122; i++){
           if(i%2==0) {
               System.out.println((char) (i));
           }
               else {
                   int cal = i-32;
                   System.out.println((char)(cal));
               }

            }*/


      /*  int n =5;
        int count = 1;
        for(int i=1; i<=n; i++){
          //  count = i;
            for(int j=1; j<=n; j++){
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }*/
       /* int n = 5;
        int count;
        for(int i=1; i<=n; i++){
            count = i;
            for(int j=1; j<=i; j++){
                System.out.print(count);
                count++;
            }
            System.out.println();
        }*/
       /* Scanner sc = new Scanner(System.in);
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n -i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }*/

      /*  Scanner sc = new Scanner(System.in);
        int n =6;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j*5+" ");
            }
            System.out.println();
        }*/
      /*  Scanner sc = new Scanner((System.in));
        int n =5;
        for(int i=1; i<=n; i++){
            for (int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int k=1; k<=i; k++ ){
                System.out.print("*"+" ");
            }
            System.out.println();
        }*/
      /*  Scanner sc = new Scanner(System.in);
        int row =4;
        int col =5;
        for(int i=1; i<=row; i++){
          for(int j=1; j<=col; j++){
              if(i==1 || i==row || j==1 || j==col){
                  System.out.print("*");
              }else{
                  System.out.print(" ");

              }
          }
            System.out.println();
        }*/

       Scanner sc = new Scanner(System.in);
        int n =7;
        for(int i =n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
    }


    }
}








