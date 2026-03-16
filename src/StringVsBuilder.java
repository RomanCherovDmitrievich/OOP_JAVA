public class StringVsBuilder {
    public static void main(String[] args) {
        //create a new StringBuilder object named str
        StringBuilder str = new StringBuilder("Test immutability");
        //create a new String object named str2
        String str2 = "Test immutability";
        System.out.println("StringBuilder: " + str.hashCode());
        System.out.println("String: " + str2.hashCode());
        str.replace(0, str.length(), "HelloWorld");
        str2="HelloWorld";
        System.out.println("StringBuilder: " + str.hashCode());
        System.out.println("String: " + str2.hashCode());
    }//end method main
}//end class StringVsBuilder