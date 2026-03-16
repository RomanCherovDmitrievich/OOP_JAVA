import java.util.ArrayList;

public class StringExample {
    public static void main(String[] args) {
        String str = "Sample String";
        displayStringBackward(str);
        displayString(str);
        searchString(str, 'S');
        parser();

        String sentence = "This is my sentence";
        String[] tokens = sentence.split("[ie]");
    }

    static void parser(){
        String str = "Parse this String";
        ArrayList<String> words = new ArrayList<String>();
        while(str.length() > 0){
            for(int i=0; i<str.length(); i++){
                if(i==str.length()-1){
                    words.add(str.substring(0));
                    str = "";
                    break;
                }
                else if(str.charAt(i)==' '){
                    words.add(str.substring(0,i));
                    str=str.substring(i+1);
                    break;
                }//endif
            }//endfor
        }//endwhile
        for(String s : words)
            System.out.print(s + ' ');
    }
    static void searchString(String str, char c) {
        int count=0;
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i) == c)
            count++;
        }//endfor
        System.out.println("The character " + c + " appears in the text " + count + " times.");
    }
    static void displayStringBackward(String str)
    {
        String strBackwards = "";
        //read the array backwards and store the characters in strBackwards
        for(int i=str.length()-1; i>=0 ; i--){
        strBackwards+=str.substring(i,i+1);
        }//endfor
        System.out.println(strBackwards);
    }

    static void displayString(String str)
    {
        System.out.println(str);
        for(int index=0;index<str.length();index++){
            System.out.println(str.charAt(index));}
    }//end method displayString
}

