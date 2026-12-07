package Unit2_SelectionIteration.StringMethods.Iteration;

/**
 * @author marilounanderson on 07/12/2026
 */
public class EvenOddNumbers {

    //return true if num is even, false otherwise
    public static boolean isEven(int num){
        return num % 2 == 0;
    }
    //use the isEven method
    //use a while loop
    //print all the even numbers from min to max, inclusive on one line
    public static void printEvens(int min, int max){
        int x = min;
        while(x <= max){
            if(isEven(x)){
                System.out.print(x + " ");
            }
            x++;
        }
    }
    //count and return the number of odd numbers from min to max, inclusive
    //use the isEven method
    //use a while loop
    public static int countOdd(int min, int max){
        int num = min;
        int oddNum = 0;
        while(num <= max){
            if(!isEven(num)){
                oddNum++;
            }
            num++;
        }
        return oddNum;
    }
    //a factorial is a product of all possible integers from 1 to that number
    //or from that number to 1
    //returns the factorial
    //use a while loop
    public static int getFactorial(int num){
        int x = 1;
        int f = 1;
        while(num >= x){
            f = f * x;
            x++;
        }
        return f;
    }
}

class TestEON{
    static void main() {
        EvenOddNumbers.printEvens(1, 10);
        System.out.println();
        System.out.println(EvenOddNumbers.getFactorial(3));
    }
}
