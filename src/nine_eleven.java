class Value<T>{
    T num;
    Value(T num) {
        this.num = num;
    }
}
public class nine_eleven {
    public static void main(String[] args) {
        Value<Double> value = new Value<Double>(9.0);
        System.out.println(value.num);
        change(value.num);
    }
    
    public static <T> void change(T num){
        if ((double)num > 14.0)
            System.out.println(forward((double)num));
        else
            System.out.println(backward((double)num));
    }

    public static double forward(double limit) {
        //Declare local variables.
        double num1 = 5, result = 0;
        //Add n to r, d times.
        for (double i = 0; i < limit; i++) {
            result += num1;
        }//endfor
        return result;
    }//end method forward

    public static double backward(double limit) {
        // Declare local variable.
        double num = 5;
        if (limit <= 1)//base case
            return num;
        else
            return backward(limit - 1) + num;
        //endif
    }//end method backward
}
