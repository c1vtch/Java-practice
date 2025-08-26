import java.util.ArrayList;
public class Arrays {
    public static void main(String args []){
        // Static arrays
        String [] names = new String[5];
        String [] lastNames = {"Miller", "Roset", "Matinez", "Santos", "Ericson"};// will only allow 5 values not more
        names[0] = "Alex";
        names[1] = "Anna";
        names[2] = "Robert";
        names[3] = "Leon";
        names[4] = "Francis"; 

        System.out.println(names.length);
        System.out.println(lastNames.length);


        //Dynamic arrays
        ArrayList<String> fullNames = new ArrayList<String>();
        fullNames.add("Alex Miller");
        fullNames.add("Anna Rosset");
        fullNames.add("Alex Miller");

        System.out.println(fullNames.size());
        System.out.println(fullNames.get(1));
        for(String name : fullNames){
            System.out.println(name);
        }
        fullNames.remove("Alex Miller");

    }
}
