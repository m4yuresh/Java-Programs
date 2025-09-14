package MyFirstPackage;

import java.util.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

class PracticeonArray_Linklist {

    public static void main(String[] args) {
//Q1 < Create ArrayList. Add Some Elements And Print Out The Collection > 
        List<String> Students = Arrays.asList("Ketan", "Vivhan", "Varad", "Yashodhan", "Shrirang", "Tejas", "Akshay");
        List<String> SResultQ1 = Students.stream().collect(Collectors.toList());
        System.out.println("Result Of Question 1 :          ");
        System.out.println(SResultQ1);

//Q2 < Write Java Program to iterate in linkedList in Reverse Order >
        LinkedList<String> Q2 = new LinkedList<>();
        Q2.add("Ketan");
        Q2.add("Vivhan");
        Q2.add("Varad");
        Q2.add("Yashodhan");
        Q2.add("Shrirang");
        Q2.add("Tejas");
        Q2.add("Akshay");
        System.out.println("=============================================================");
        System.out.println("Result Of Question 2 :          ");
        System.out.println("Origional List Before Reversing : " + Q2);
        System.out.println("After Reverse {--------");
        Iterator Reverse = Q2.descendingIterator();
        while (Reverse.hasNext()) {
            System.out.println(Reverse.next());
        }
        System.out.println("--------}");

//Q3 < Write a Program to Count no. of Elements in Priority Queue >
        PriorityQueue<String> Q3 = new PriorityQueue<>();
        Q3.add("Ketan");
        Q3.add("Vivhan");
        Q3.add("Varad");
        Q3.add("Yashodhan");
        Q3.add("Shrirang");
        Q3.add("Tejas");
        Q3.add("Akshay");
        System.out.println("=============================================================");
        System.out.println("Result Of Question 3 :          ");
        System.out.println("Priority Queue : " + Q3);
        System.out.println("Total No. Of Elements in Priority Queue is : " + Q3.size());

//Q4 < Write a Program to Extract a Portion of ArrayList >
        List<String> extract = Arrays.asList("Ketan", "Vivhan", "Varad", "Yashodhan", "Shrirang", "Tejas", "Akshay");
        List<String> Q4 = extract.stream().collect(Collectors.toList()).subList(2, 6);
        System.out.println("=============================================================");
        System.out.println("Result Of Question 4 :          ");
        System.out.println("Origional List Before Extraction : " + extract);
        System.out.println("Extracted List Is : " + Q4);

//Q5 < Write a Program to Swap Elements(any two) in a LinkList >
        LinkedList<String> Q5 = new LinkedList<>();
        Q5.add("One");
        Q5.add("Two");
        Q5.add("Three");
        Q5.add("Four");
        Q5.add("Five");
        System.out.println("=============================================================");
        System.out.println("Result Of Question 5 :          ");
        System.out.println("Elements Before Swap : " + Q5);
        Collections.swap(Q5, 0, 4);
        System.out.println("Swapped Elements Are : " + Q5);

    }

}
