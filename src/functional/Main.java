package functional;

import java.util.*;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        IColorable ojb = new Shape();
        ojb.draw();
        ojb.printColor("Red");
        IColorable.erase();
        // function interface dung san}
        // lambda expression: la 1 cau truc duoc su dung de truyen 1 function interface vao 1 doi tuong
//        IFunctional i1 = new Cat();
//        IFunctional i2 = () -> System.out.println("Saving...");
        IFunctional lb = (a,b) -> a + b;
        System.out.println(lb.calculate(5, 10));

        Comparator<Cat> com1 = (c1, c2) -> c1.getAge() - c2.getAge();
        Collections.sort(new ArrayList<>(), com1);
        int[] arr ={1,2,3,4,5};
        Arrays.stream(arr).map(value -> value*value).
                forEach(t -> System.out.println(t));
    }
}
