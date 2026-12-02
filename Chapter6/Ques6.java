package Chapter6;

public class Ques6 {
    public static void main(String[] args) {
        int [] arr= {10,30,45,67,233,7,889};
        System.out.print("Original array is : " );
        for (int e : arr) {
            System.out.print(e+ " ");
        }
        System.out.println("\n");
        int max =arr[0];
        for (int i=0;i<arr.length;i++) {
            if (arr[i]>max) {
                max= arr[i];
            }   
        }
        System.out.println("Maximum element in the array is : "+max);
    }
}
