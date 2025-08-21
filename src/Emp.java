public class Emp {
    int id;
    String name;
    Emp(int id,String name) {
     this. id = id;
      this. name = name;
    }

    public static void main(String[] args) {
        Emp e1 = new Emp(101,"Amit");
        System.out.println(e1.id);
        System.out.println(e1.name);
    }
    }

