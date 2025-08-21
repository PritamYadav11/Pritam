public class Account {
   /* String accountNumber;
    String accounholder;
    double Balance;

   Account(){
       System.out.println();
   }
   Account(String name, double )

    public Account(double initialiseAccount){
        if(initialiseAccount>=0){
            this.Balance=initialiseAccount;
        }else{
            System.out.println("amount can't be negative");
            this.Balance=0;
        }
    }
    public void depositeMoney(double amount){
        if(amount >0){
            this.Balance+=amount;
            System.out.println(amount+this.Balance);
        }else {
            System.out.println("invalid");
        }
    }
    public void withdrawMoney(double amount){
        if(amount>0){
            if(this.Balance>=amount){
                this.Balance-=amount;
                System.out.println(amount + this.Balance);
            }else{
                System.out.println("invalid amount");
            }
        }else{
            System.out.println("invalid");
        }
    }
    public double checkBalance(){
        return Balance;
    }
    public static void main(String[] args){
        Account a1=new Account(12000, "shalu")
    }*/
    //   string //
//public static void main(String[] args){
    //   String s="hello world";
    //  int length = s.length();
    //   System.out.println("length of string:"+length);
    //   char firstChar =s.charAt(index:0);
    //   System.out.println("Frist charater:"+firstChar);
    //   String substrin= s.substring(beginIndex:7);
    //  System.out.println("Subsrting:"+substring);
    //   string upperCase=s.toUpperCase();
    //   System.out.println("");
    //  String uppercase=s.toUpperCase();
    //  System.out.println(uppercase);

    //   String lowerCase=s.toLowerCase();
    //   System.out.println(lowerCase);

    //   String concat=s.concat("bye");
    //  System.out.println(concat);

    //  String replace=s.replace('h','b');
    //  System.out.println(replace);
    public static  boolean palindroneString (String str) {
        //  String s1="Coding Thinker";
        //   char[] ch={'c','o','d','i','n','g'};
        //   String s2=new  String(ch);
        //   System.out.println(s1);
        //   String s3=new  String("Coding Thinker");
        //  System.out.println(s2);
        //  System.out.println(s3);
        //  }

        //   String str = "Tanu";
        //   String str1 = "tanu";
        //   String str2=new String ("Tanu");
        //   System.out.println(str.equals(str1));
        //   System.out.println(str1.equals(str2));
        //  System.out.println(str.equals(str2));
        //  System.out.println(str.equalsIgnoreCase(str1));
        //   System.out.println(str.compareTo(str1));
        //  System.out.println(str.compareTo(str2));
        //   System.out.println(str1.compareTo(str));
        str = str.toLowerCase();
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left)!= str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        String input="aabbaa";
        boolean palindrone=palindroneString(input);
        System.out.println("reverseed String is:"+palindrone);
    }

    }






