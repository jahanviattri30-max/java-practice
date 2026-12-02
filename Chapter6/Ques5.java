package Chapter6;

public class Ques5 {
    public static void main(String[] args) {
        int[] arr={7,8,9,10,13};
        System.out.println("Original array is :" );
        for (int a : arr) {
            System.out.print(a+" ");
        }
       int n= Math.floorDiv(arr.length, 2); //FLOOR DIV USE//
       int l= arr.length;
       int swap;
       for (int i=0;i<=n;i++) { //LOGICCCCCC
        swap = arr[i];
        arr[i]=arr[l-i-1];
        arr[l-i-1]=swap;
        }
        System.out.println("\n");
        System.out.println("Reverse array is : ");
        for (int element : arr) {
            System.out.print(element+" ");
        }
    }
}
