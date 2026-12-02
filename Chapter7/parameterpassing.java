package Chapter7;

public class parameterpassing {
    //   * PARAMETER PASSING *
    static void change(int [] a){
        a[0] =98;
    }
    public static void main(String[] args) {
        int [] marks = {45,66,76,67,89,78,50};
        System.out.println("Original array :");
        for (int i : marks) {
            System.out.print(i + " ");
        }
        change(marks);
        System.out.println("\n");
        System.out.println("Result after change is: ");
        for (int element : marks) {
            System.out.print(element + " ");
        }
    }
}
