import java.util.Scanner;

public class see {
    public static void main(String[] args) {
       /* int a=10;
        a+=2;
        System.out.println(a);
        int b=20;
        b-=2;
        System.out.println(b);
        int c = 15;
        c*=5;
        System.out.println(c);
        int d = 20;
        d/=10;
        System.out.println(d);*/
       /* int a=6;
        int b=8;
        System.out.println(a==b);
        System.out.println(a<b);
        System.out.println(a>b);
        System.out.println(a<=b);
        System.out.println(a>=b);
        System.out.println(a!=b);

        */
        Scanner sc = new Scanner(System.in);
        int id = 0000;
        int age = 17;
        if (id == 0000) {
            if (age > 18) {
                System.out.println("Offer Applied");
            } else {
                System.out.println("Age criteria not match");

            }
        } else {
            System.out.println("Invalid Id");
        }


    }


}