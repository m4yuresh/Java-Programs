package MyFirstPackage;

import java.util.*;
import java.util.regex.*;

class Regular_Expression {

    public String abc(String str) {
        if (str.matches(".*[A-Z]")) {
            return "Found a Match";
        } else {
            return "Not Found";
        }

    }

    public static void main(String[] args) {
        String str, st1;
        st1 = "JAVA java";
        str = "PYTHON is an Programming Langauge, Which has 3different edditions J2SE,J2EE,j2ME,11Python Is an Object 33Oriented Programming Langauge";
        Regular_Expression re = new Regular_Expression();
        re.abc("Hello");

        //Q1
        Pattern p1 = Pattern.compile("A-Z");
        Matcher m1 = p1.matcher(st1);
        System.out.println(st1);

        //Q2
        Pattern p2 = Pattern.compile(".*[A-Z].*");
        Matcher m2 = p2.matcher(str);
        System.out.println(str);
//        while (m2.find()) {
//            System.out.println("String Starting From" + m2.start() + "To" + m2.end());
//        }

        //Q3
        Pattern pp = Pattern.compile("Python", Pattern.CASE_INSENSITIVE);
        Matcher m = pp.matcher(str);
        System.out.println(m.replaceAll("Java"));

        //Q5
        Pattern p5 = Pattern.compile("\\s");
        Matcher m5 = p5.matcher(str);
        System.out.println(m5.replaceAll(""));
//        while (m.find()) {
//
//        }
    }
}
