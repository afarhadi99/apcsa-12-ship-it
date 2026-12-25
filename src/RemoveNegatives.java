import java.util.ArrayList;

public class RemoveNegatives {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(3);
        nums.add(-1);
        nums.add(-2);
        nums.add(5);
        nums.add(-4);
        removeNegatives(nums);
        System.out.println(nums); // should print [3, 5]
    }

    public static void removeNegatives(ArrayList<Integer> list) {
        // remove every negative number. Skip nothing.
    }
}
