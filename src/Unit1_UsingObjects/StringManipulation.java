package Unit1_UsingObjects;

/**
 * @author marilounanderson on 10/11/2026
 */
public class StringManipulation {
    private String word;            //singe word
    private String compoundWord;    //multiword

    public StringManipulation(String w, String cw) {
        this.word = w;
        this.compoundWord = cw;
    }

    /*
    combines two random letters, one from word and
    one from compoundWord
    in all caps
     */
    public String getTwoLetters() {
        int index1 = (int) (Math.random() * word.length());
        int index2 = (int) (Math.random() * compoundWord.length());
        String letters = word.substring(index1, index1 + 1) +
                compoundWord.substring(index2, index2 + 1);
        return letters.toUpperCase();
    }

    /**
     * extract the middle three letters of word
     * assume that word is more than 3 letters
     * @return the three letters
     */
    public String getMiddleThree() {
        int wordIndex = word.length() / 2;
        String mid = word.substring(wordIndex - 1, wordIndex + 2);
        return mid;
    }

    /**
     * Removes a portion of the text from start to end inclusive
     * school-bus
     *      start = 0
     *      end = 7
            return us
     * @param start
     * @param end
     * @return
     */
    public String chopCompoundWord(int start, int end){
        String startCW = compoundWord.substring(0, start);
        String endCW = compoundWord.substring(end + 1);
        return startCW + endCW;
    }
}

class TestSM{
    static void main(){
        StringManipulation sm = new StringManipulation("Computer", "Ice-cream");
        System.out.println(sm.getTwoLetters());
        System.out.println(sm.getMiddleThree());
        System.out.println(sm.chopCompoundWord(4, 5));
    }
}
