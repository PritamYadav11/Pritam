import java.io.*;
import java.util.*;
public class solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       /* int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        if (x % 3 == 0) {
            if (y > 200) {
                z = z + 10;
            } else if (y >= 50 && y < 100) {
                z = z + 4;
            } else if (y < 50) {
                z = z + 1;
            }
        } else {
            if (y >= 200) {
                z = z + 3;
            } else if (y >= 100 && y < 200) {
                z = z + 2;
            } else if (y < 100) {
                z = z + 1;
            }
        }

        System.out.println(z + 10);*/

        //loops

//        System.out.println("Enter the number");
//        int n = sc.nextInt();
//        int rev=0;
//        while (n>0){
//            int rem = n%10;
 //           rev = rev*10+rem;
//            n = n/10;
//            System.out.println("Reverse Number is"+rev);
 //       }
//         palindrome

      /*  System.out.println("Enter the number");
        int n = sc.nextInt();
        int temp = n;
        int rev=0;
        while (temp>0) {
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }
        if (rev == n) {
            System.out.println("Palindrome");
        }else{
            System.out.println("Number is not Palindrome");

        }*/

 //       System.out.println("Enter any number");
//        int n = sc.nextInt();
//        int sum=0;
//        while (n>0) {
 //           int rem = n % 10;
 //           sum = sum + rem;
 //           n = n / 10;
  //      }
//        System.out.println("the sum is" + sum);

// cheak prime number


        int n = sc.nextInt();
        boolean flag = true;
        int a =2;
        while (n>a && flag==true) {
            if (n % a == 0) {
                flag = false;
            }
            a++;
        }
        if (flag==true) {
            System.out.println("Number is prime");
        }else{
            System.out.println("Number is not prime");
            
        }






    }
}



