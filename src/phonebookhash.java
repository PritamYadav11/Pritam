import java.util.HashMap;

public class phonebookhash {
    private HashMap<String,String> phonebook;
    public phonebookhash(){
        phonebook=new HashMap<>();


    }
    public void addEntry(String name,String number){
        phonebook.put(name,number);
    }
    public String searchNumber(String name){
        return phonebook.getOrDefault(name,"Number not found");
    }
    public void printAllEntries(){
        if(phonebook.isEmpty()){
            System.out.println("phone book is Empty");
            return;
        }

    }
}
