    package Chapter6;
    import java.util.Scanner;
    public class Ques2 {
    public static void main(String[] args) {
        System.out.println("Enter the number to be searched : ");
        Scanner abc = new Scanner(System.in);
        int search = abc.nextInt();
        boolean found= false;
        int [] arr= {100,56,67,89,90,66};
        for (int i=0; i<arr.length;i++) {
            if (search == arr[i]) {
                found =true;
                break;
            }
        }
        if (found) {
            System.out.println("Element is in the array");
        }
        else{
            System.out.println("Element not found in the array");
        }
        abc.close();
    }

    }
