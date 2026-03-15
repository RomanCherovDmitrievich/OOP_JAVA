public class SortExample {
    public static void main(String[] args) {
        int[] numbers = {40, 7, 59, 4, 1};
        displayValues(numbers);
        //sequentialSearch(numbers, 13);
        //sequentialSearch(numbers, 7);
        binarySearch(numbers, 7);
        //Object f = binsearch(numbers, 1);
        //System.out.println(f);

        selectionSort(numbers);
        int found = binarySearchIndex(numbers, 7);
        if(found!= -1)
            System.out.println("The value is found at position " + found);
        else
            System.out.println("The value is not found");
        bubbleSort(numbers);
        displayValues(numbers);
    }

    static Object binsearch(int[] numbers, int value){
        int low = 0;
        int high = numbers.length - 1;
        while (high >= low){
            int middle = (low + high) / 2;
            if (numbers[middle] == value){
                System.out.println("The number " + value + " is at position " + middle + " in the list");
                return middle;
            }
            if (numbers[middle] < value){
                low = middle + 1;
            }
            if (numbers[middle] > value){
                high = middle - 1;
            }
        }
        return false;
    }


    static public void binarySearch(int[] numbers, int value){
        int low = 0;
        int high = numbers.length - 1;
        while (high >= low){
            int middle = (low + high) / 2;
            if (numbers[middle] == value){
                System.out.println("The number " + value + " is at position " + middle + " in the list");
                return;
            }
            if (numbers[middle] < value){
                low = middle + 1;
            }
            if (numbers[middle] > value){
                high = middle - 1;
            }
        }
        System.out.println("The number " + value + " is not in the list");
    }
    //37 binary search boolean
    static boolean binarySearchBoolean(int[] numbers, int value){
        int low = 0;
        int high = numbers.length - 1;
        while (high >= low){
            int middle = (low + high) / 2;
            if (numbers[middle] == value){
                return true;
            }
            if (numbers[middle] < value){
                low = middle + 1;
            }
            if (numbers[middle] > value){
                high = middle - 1;
            }
        }
        return false;
    }
    //39 binary search index
    static int binarySearchIndex(int[] numbers, int value){
        int low = 0;
        int high = numbers.length - 1;
        while (high >= low){
            int middle = (low + high) / 2;
            if (numbers[middle] == value){
                return middle;
            }
            if (numbers[middle] < value){
                low = middle + 1;
            }
            if (numbers[middle] > value){
                high = middle - 1;
            }
        }
        return -1;
    }

    
    static void sequentialSearch(int[] numbers, int value) {
        for(int i = 0; i < numbers.length; i++) {
            if(numbers[i] == value) {
                System.out.println("The number "+ value + " is at position " + i + " in the list");
                return;
            }//endif
        }//endfor
        System.out.println("The number "+ value + " is not in the list");
    }

    static void bubbleSort(int[] numbers) {
        for(int i=0; i<numbers.length; i++)
        {
            boolean flag = false;
            for(int j=0; j<numbers.length-i-1; j++)
            {
                if(numbers[j]>numbers[j+1])
                {
                    flag = true;
                    int temp = numbers[j+1];
                    numbers[j+1] = numbers[j];
                    numbers[j] = temp;
                }
            }
            if(!flag){
                return;
            }
        }
    }

    static void selectionSort(int[] numbers) {
        int indexMin = 0;
        for(int i = 0; i< numbers.length; i++){
            indexMin = i;
            for(int j = i + 1; j < numbers.length; j++){
                if(numbers[j] < numbers[indexMin]){
                    indexMin = j;
                }
            }
            int temp = numbers[i]; //use temp to store the value
            numbers[i] = numbers[indexMin];
            numbers[indexMin] = temp; 
        }
    }
    static void displayValues(int[] numbers) {
        for(int i = 0; i< numbers.length; i++){
            System.out.print(numbers[i] + " ");
        }//endfor
        System.out.println("\n");
    }//end method displayValues
}
