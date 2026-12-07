package Unit1_UsingObjects.UserGenerator;

/**
 * @author marilounanderson on 06/11/2026
 */
public class UsernameGenerator {
    private String firstName;
    private String lastName;
    private int length;
    private int ID;

    private static int totalusers = 0;

    public UsernameGenerator(String firstName, String lastName, int length){
        this.firstName = firstName;
        this.lastName = lastName;
        this.length = length;
        totalusers++;
        this.ID = totalusers;
    }

    public String getSimpleUsername(){
        //get middle indices of the firstName and lastname
        int firstMiddle = firstName.length() / 2;
        int lastMiddle = lastName.length() / 2;

        String fMiddleThree = firstName.substring(firstMiddle - 1, firstMiddle + 2);
        String lMiddleThree = lastName.substring(lastMiddle - 1, lastMiddle + 2);

        return fMiddleThree + lMiddleThree;
    }

    public String getIntermediateUsername(){
        int ran1 = (int)(Math.random() * firstName.length());
        String char1 = firstName.substring(ran1, ran1 + 1);

        int ran2 = (int)(Math.random() * lastName.length());
        String char2 = lastName.substring(ran2, ran2 + 1);

        int min = (int)(Math.pow(10, length - 1));
        int max = (int)(Math.pow(10, length) - 1);
        int finalRand = (int)(Math.random() * (max - min + 1) + min);

        return char1 + char2 + finalRand;
    }

    public String getAdvancedUsername(){
        return firstName.substring(0, 1) + lastName.substring(0, 1) + ID;
    }

    public static int getTotalusers(){
        return totalusers;
    }

}

class TestUsernameGenerator{
    static void main(){
        
    }
}
