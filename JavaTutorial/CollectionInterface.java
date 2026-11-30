import java.util.HashMap;
import java.util.Map;

public class CollectionInterface {
    public  static  void  main(String a[]){
        //Collection<Integer> nums = new ArrayList<>();
        //List<Integer> nums = new ArrayList<>();
        //Set<Integer> nums = new HashSet<Integer>(); // set has uniqe value
        //Set<Integer> nums = new TreeSet<Integer>(); // TreeSet has sorted value
        // Collection<Integer> nums = new TreeSet<Integer>();
        // nums.add(6);
        // nums.add(5);
        // nums.add(8);
        // nums.add(1);
        // nums.add(9);
        // //nums.add(9);
        // Iterator<Integer> values = nums.iterator();
        // while (values.hasNext())
        //     System.out.println(values.hasNext());
        // for(int n : nums)
        // {
        //     System.out.println(n);
        // }
        Map<String,Integer> students = new HashMap<>();
        students.put("Navin", 66);
        students.put("Harsh", 23);
        students.put("Sushil", 67);
        students.put("Kiran", 92);

        System.out.println(students.keySet());
        for(String key : students.keySet()){
            System.out.println(key + ":" + students.get(key));
        }

    }
}
