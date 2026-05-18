import java.sql.Array;
import java.util.ArrayList;
import java.util.*;

public class ExSeminar {
    public static void main(String[] args) {

        //1. Create an ArrayList<String> of student names

        //Add at least 5 names
        List<String> student = new ArrayList<>();
        student.add("Ionel");
        student.add("Gigel");
        student.add("Costel");
        student.add("Florinel");
        student.add("Titi");

        //Print all names
        System.out.println(student); //printeaza toata lista

//        student.stream().forEach(x -> System.out.println(x)); //printeaza pe cate un rand elementele listei
//
//        for(String s : student) //printeaza pe cate un rand elementele listei
//            System.out.println(s);


        //Remove the 3rd name
        student.remove(2);
        System.out.println(student);


        //2. Sum of Integers

        // Create a List<Integer>
        List<Integer> list = new ArrayList<>();

        //Add 10 numbers
        for (int i = 0; i < 10; i++)
            list.add(i);
        System.out.println(list);

        // Calculate the sum and average
        int sum = list.stream().mapToInt(Integer::intValue).sum();
        //stream - transforma dintr-un array intr-o succesiune de numere
        //mapToInt: Returns an IntStream consisting of the results of applying the given function to the elements of this stream
        System.out.println(sum);

        float avg = (list.stream().mapToInt(Integer::intValue).sum()) / (float) list.size();
        System.out.println(avg);


        //3. Reverse a list:    Given a list of integers, reverse it manually
//        for(int i=0; i<list.size()/2; i++)
//        {
//            int aux = list.get(i);
//            list.add(i, list.get(list.size()-i-1));
//            list.add(list.size()-i-1, aux);
//        }
        //System.out.println(list);


        //4. Unique Words Counter
        //Given a sentence, split it into words

        Set<String> s = new HashSet<>();
        s.add("Seminarul 5 de Java");
        System.out.println(s);

        String[] stringArray = new String[s.size()];
        }
    }
