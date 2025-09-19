import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Stackimplemetation stack=new Stackimplemetation(7);
//        stack.insert1(2);
//        stack.insert1(65);
//        stack.print();
//        System.out.println(stack.size);
//        System.out.println(stack.delete1());
//        System.out.println(stack.peak());
//        System.out.println(stack.capacity());
        ArrayListImplementation AL=new ArrayListImplementation(5);
        AL.add(1);
        AL.add(2);
        AL.add(3);
        AL.add(4);
        AL.add(5);
        System.out.println(AL.remove());
        //AL.addfirst(0);
        //System.out.println(AL.removefirst());
        System.out.println(Arrays.toString(AL.a));

    }

}