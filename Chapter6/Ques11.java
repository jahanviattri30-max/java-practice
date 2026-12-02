package Chapter6;

public class Ques11 {
    public static void main(String[] args) {
        double [] arr = {33,30,19,21,16,23};
        double sum=0;
        double avg=0;
        for (double element : arr) {
            sum=sum+element;
        }
         avg= sum/arr.length;
        System.out.println("The average value of the array is :"+avg);


    }
}
