package Unit1_UsingObjects.MessageEditor;

/**
 * @author marilounanderson on 04/11/2026
 */
public class MessageEditor {
    //assume that the message is a two-word phrase
    private String message;

    public MessageEditor(String m){
        message = m;
    }
    // Swap the two words
    // break the phrase and swap the words
    // tie it >> it tie
    public String swapWords(){
        int indexSpace = message.indexOf(" ");
        String first = message.substring(0, indexSpace);
        String second = message.substring(indexSpace + 1);
        return second + " " + first;

    }
    //return a random character from message
    //the character can be a space
    public String getRandomChar(){
        //generates random number from 0 to last index
        int randomIndex = (int)(Math.random() * message.length());
        //generates a single random letter
        return message.substring(randomIndex, randomIndex + 1);
    }
    //extract the middle letter of each word
    //combine the two
    //assume that each word is > 3 characters in length
    //cat hat >> aa
    //heat beat >> aa
    public String getMiddleLetters(){
        return null;
    }




}
