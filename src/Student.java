public class Student {
    int id;
    int rollno;
    String name;
    public void setValues(int a,int b,String c){
        id=a;
        rollno = b;
        name = c;
    }
    public void displayvalues(){
        System.out.println("id:"+id+" Roll Number:"+rollno+"Name:+name");
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.setValues(101,23,"ram");
        s1.displayvalues();
    }


}