package Day09;

import java.util.Locale;

public class Practice_set_3 {
    static void main() {
//        Problem 1
        String name = "PRANAY";
        name = name.toLowerCase();
        System.out.println(name);

//        Problem 2
        String text = "to lower case";
        text = text.replace(" ","_");
        System.out.println(text);

//        problem 3
        String letter = "Dear <|name|>,Thanks a lot!";
        letter = letter.replace("<|name|>","Pranay");
        System.out.println(letter);

//        problem 4
        String myString = "This string  contain   double and tripple spaces";
        System.out.println(myString.indexOf("  "));
        System.out.println(myString.indexOf("   "));

//        problem 5
        String myLetter = "Dear Pranay,\n\tI can do it\n\t Alone";
        System.out.println(myLetter);

    }
}
