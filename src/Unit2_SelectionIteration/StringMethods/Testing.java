package Unit2_SelectionIteration.StringMethods;

/**
 * @author marilounanderson on 20/11/2026
 */
public class Testing {
    static void main() {
        int a = 10;
        double b = 10.0;
        boolean isEqual = a == b;
        System.out.println(isEqual);        //true
        System.out.println(a > b);          //false

        String word1 = "cat";
        String word2 = "Cat";
        boolean result1 = word1.equals(word2);
        boolean result2 = word1.equalsIgnoreCase(word2);
        System.out.println(result1);        //false
        System.out.println(result2);        //true


    }
}
