package Chapter6;

public class Ques12 {
    public static void main(String[] args) {
        int [] arr ={19,67,76,88,79,55,33};
        int largest = arr[0];
        int secondlargest = arr[0];
        for (int element : arr) {
            if (element>largest) {
                secondlargest=largest;
                largest=element;   
            }
            else if (element>secondlargest && element !=largest) {
                secondlargest=element;
                
            }
        }
        System.out.println("The largest number in the array is "+largest);
        System.out.println("The second largest number in the array is :"+secondlargest);
    }
}
