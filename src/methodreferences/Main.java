package methodreferences;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
//        for(String name : names){
//            Printer.print(name);
//        }
//        for (String name : names) {
//            Printer.print(name);
//        }
//        names.forEach(Printer::print);
//        names.forEach(Printer::print);
//        // bien doi thanh danh sach Student
//        List<Student> studentList = names.stream().map(Student::new).toList();
//        // duyet ra danh sach student co chu h trong ten
//        for(Student student : studentList){
//            if(student.getName().contains("h")){
//                System.out.println(student);
//            }
//        }
//        // sap xep truoc khi in ra
//        studentList.stream().filter(student -> student.getName().contains("h"))
//.sorted((s1, s2) ->s1.getName().compareTo(s2.getName()))
//                .forEach(System.out::println);
        System.out.println("--------------------------");
        Random random = new Random();
        List<Integer> integers = new ArrayList<>();
        integers = Stream.generate(() -> random.nextInt(100)).limit(20).toList();
        System.out.println(integers);
        System.out.println("-----------------------------------------");
        integers.forEach(a -> System.out.println(a));
        System.out.println("-----------------------------------------");

        integers.stream().filter(a -> a % 3 == 0).forEach(System.out::println);
        System.out.println("-----------------------------------------");

        integers.stream().map(a -> Math.pow(a, 2)).forEach(System.out::println);
        System.out.println("-----------------------------------------");

        long total = integers.stream().reduce(Integer::sum).orElse(0);
    }
}

