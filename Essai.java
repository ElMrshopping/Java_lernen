
import java.util.Stack;

public class Essai {
    public static void main(String []args)
    {
       Stack <Integer> stack = new Stack<>();
       stack.add(4);
       stack.add(2);
       for (int elem : stack) {
           System.out.println(elem);
       }
    }
}
