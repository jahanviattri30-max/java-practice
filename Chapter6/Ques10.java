package Chapter6;

public class Ques10 {
    public static void main(String[] args) {
        int [] arr = {20,29,67,76,88,79,55,33};
        boolean found = false;
        for (int element : arr) {
            if (element ==55) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Yes, 55 is present in the array");
        }
        else{
            System.out.println("55 is not present in the array ");
        }
        
    }
}
