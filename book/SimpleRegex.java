import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SimpleRegex{
    public static void main(String[] args) {
        Pattern pattern = java.util.regex.Pattern.compile("\\d\\d [a-zA-Z]{2}");
        Matcher matcher1 = pattern.matcher("12 bf");

        if(matcher1.matches()){
            System.out.println("Match1");
        }

        Matcher matcher2 = pattern.matcher("89 33");

        if(matcher2.matches()){
            System.out.println("Match2");
        }
        
    }
}



//hello 4
// hello 3
//hello 2
//hello 1
//0 
//0
//0
//0