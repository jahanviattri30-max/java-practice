package Chapter6;

public class Ques7 {
    public static void main(String[] args) {
        int [] arr= {10,30,45,67,233,7,889};
        System.out.println("The matrix is :");
        for (int element : arr) {
            System.out.print(element +" ");
        }
        System.out.println("\n");
        int min= arr[0];
        for (int i=0;i<arr.length;i++) {
            if (arr[i]<min) {
               min=arr[i];
            }
        }
        System.out.print("The smallest number is :" + min);
    }
}
