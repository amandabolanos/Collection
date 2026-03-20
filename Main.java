
import java.util.ArrayList;
import java.util.Collection;

public class Main{
    public static <E> void main(String[] args){
        Collection<String> array1 = new ArrayList<>();
        Collection<String> array2 = new ArrayList<>();

        //isEmpty
        System.out.println(array1.isEmpty());
        System.out.println(array1.size());

        //Add
        array1.add("Strawberry");
        System.out.println(array1.size());

        //Array 2
        array2.add("Watermelon");
        array2.add("Apple");

        //addAll (se suma todo lo que ya tiene el otro arreglo)
        array1.addAll(array2);
        System.out.println(array1.size());

        //Probar el Contains 
        System.out.println(array1.contains("Watermelon"));
        
        //Contains All (prueba que contiene TODOS los elementos)
        System.out.println(array2.containsAll(array1));
        
        //Equals (el orden solo importa en el list no en el set)
         System.out.println(array1.equals(array2));

         //Remove (hace el corrimiento de una vez)
         System.out.println(array1.remove("Watermelon"));

         //RemoveAll se borra toda la collecion
        System.out.println(array1.removeAll(array2));
    }
}