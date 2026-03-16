import java.util.Scanner;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class RhymeGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String animal;
        animal = getAnimal(in);
        if(rhymningAnimal(animal))
            System.out.println("This animal rhymes with cat!");
        else
            System.out.println("This animal doesn't rhyme!");
        //endif
        in.close();
    }

    private static boolean rhymningAnimal(String animal){
        return animal.matches("[a-zA-Z](at|AT)");
        //return word.matches("[ 0-9a-zA-Z]bcde");
        //return element.matches("[0-9].");
        //return animal.matches("[a-zA-Z]{1,2}(at|AT)");
    }//end method rhymningAnimal

    private static String getAnimal(Scanner in){
        System.out.print("Please enter the name of the animal: ");
        return in.next();
    }//end method getAnimal
}//end class RyhmeGame