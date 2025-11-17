import java.util.*;
public class Demo {
    public static void main(String[] args) {
        HashMap<Integer,String> employees = new HashMap<>();
        employees.put(1,"John");
        employees.put(2,"Mary");
        employees.put(3,"Jane");
        System.out.println("using keyset");
        for(Integer id : employees.keySet()){
            System.out.println("ID"+id+" Name:"+employees.get(id));
        }
        System.out.println("using Entryset");
        for(Map.Entry<Integer,String> entry : employees.entrySet()){
            System.out.println("ID"+entry.getKey()+" Name:"+entry.getValue());
        }
    }
}
