package Unit2_SelectionIteration.StringMethods;

/**
 * @author marilounanderson on 18/11/2026
 */
public class InventoryChecker {
    //instance variable
    private String itemName;

    //constructor
    public InventoryChecker(String itemName){
        this.itemName = itemName;
    }

    //Returns true if the item is a duplicate
    public boolean isDuplicate(String otherItem){
        return itemName.equalsIgnoreCase(otherItem);
    }
    //Returns ture if the item comes after the other item
    public boolean comesAfter(String otherItem){
        return itemName.compareTo(otherItem) >= 0;
    }
    //returns the number equivalent of comparing two words
    public static void compareWords(String w1, String w2){
        int num = 0;
        if(w1.compareTo(w2) == 0){
            System.out.println(w1 + " and " + w2 + " are the same");
            num = w1.compareTo(w2);
            System.out.println("Num: " + num);
        }else if(w1.compareTo(w2) > 0){
            System.out.println(w1 + " comes after " + w2);
            num = w1.compareTo(w2);
            System.out.println("Num: " + num);
        }else{
            System.out.println(w1 + " comes before " + w2);
            num = w1.compareTo(w2);
            System.out.println("Num: " + num);
        }
    }

}

class TestIC{
    static void main(){
        InventoryChecker ic = new InventoryChecker("pencil");
        String item = "PENCIL";
        System.out.println(ic.isDuplicate(item));

        String word1 = "ball";
        String word2 = "ball";
        InventoryChecker b = new InventoryChecker(word1);
        System.out.println(b.comesAfter(word2));

        InventoryChecker.compareWords("class", "clas");


    }
}
