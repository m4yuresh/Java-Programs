package MyFirstPackage;


public class replaceAcharwithSpecialChar {

    static void repstring(String str) {
        char[] str1 = str.toCharArray();
        for (int i = 0; i < str.length(); i++) {
            int value1 = str1[i];
            int value2 = value1;
            int m = value2 % 26;
            str1[i] = (char) (m + 'a');
        }
        String str2 = String.valueOf(str1);
        System.out.println(str2);

    }

    public static void main(String[] args) {
        String str = "current";
        repstring(str);
    }

}
