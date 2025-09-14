package MyFirstPackage;

import java.util.*;
import java.util.stream.*;

class testlambda {

    public static void main(String[] args) {

        testlambda TL = new testlambda();
        List<Float> Salary = Arrays.asList(10000.0F, 15000.5F, 20000.4F, 25000.6F, 30000.7F, 40000.8F, 50000.8F);
        List<String> Name = Arrays.asList("Ram", "Shyam", "Ravi", "Kabir", "Ritesh", "Vikram");

        List<Float> Result1 = Salary.stream().map(x -> x * 0.5F).collect(Collectors.toList());
        // List<Integer> Result1= Salary.stream().filter(x->x>21211).collect(Collectors.toList());
        System.out.println(Result1);
        List<String> Result2 = Name.stream().filter(x -> x.contains("R")).collect(Collectors.toList());
        System.out.println(Result2);

    }

}
