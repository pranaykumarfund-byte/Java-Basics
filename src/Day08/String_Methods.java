package Day08;

import java.util.Locale;

public class String_Methods {
    static void main() {
        String name = "Hello";
        int value = name.length();
        System.out.println(value);
        String lstring = name.toLowerCase();
        System.out.println(lstring);
        String ustring = name.toUpperCase();
        System.out.println(ustring);
        String nonTrimmedString = "     hello     ";
        System.out.println(nonTrimmedString);
        String trimmedString;
        System.out.println(nonTrimmedString.trim());
        System.out.println(name.substring(3));
        System.out.println(name.substring(2,4));
        System.out.println(name.replace('H','p'));
        System.out.println(name);
        System.out.println(name.replace("l","ppt"));
        System.out.println(name.startsWith("He"));
        System.out.println(name.startsWith("pe"));
        System.out.println(name.endsWith("lo"));
        System.out.println(name.endsWith("pt"));
        System.out.println(name.charAt(1));
        System.out.println(name.indexOf("l"));
        System.out.println(name.indexOf("l",3));
        System.out.println(name.indexOf("ppo",3));
        System.out.println(name.lastIndexOf("l"));
        String name1 = "heppyppy";
        System.out.println(name1.lastIndexOf("ppy",4));
        System.out.println(name.equals("Hello"));
        System.out.println(name.equals("hello"));
        System.out.println(name.equalsIgnoreCase("heLLo"));
        System.out.println(name.equalsIgnoreCase("hellp"));
        System.out.println("hello kinkytail \"Mr.t\"");
        System.out.println("hi kinkytail \\ Mr.t");
        System.out.println("hi kinkytail \n Mr.t");
        System.out.println("hi kinkytail \t Mr.t");



    }
}
