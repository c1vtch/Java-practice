import java.util.HashMap;
import java.util.Set;
public class Maps {
    public static void main(String args []){
        HashMap<String, Integer> peoplesAge = new HashMap<String, Integer>();
        peoplesAge.put("Juan", 25);
        peoplesAge.put("Alex", 22);
        peoplesAge.put("Alan", 33);

        System.out.println(peoplesAge.get("Alex"));
        System.out.println(peoplesAge.size());

        Set<String> properties = peoplesAge.keySet();

        for(String clave : properties){
            System.out.println(clave = " - " + peoplesAge.get(clave));
        }
    }
}
