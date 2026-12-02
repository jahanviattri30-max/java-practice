package Chapter6;

public class Ques9 {
    public static void main(String[] args) {
        int [] arr = {10,450,67,78,99,43};
        int odd=0;
        int even =0;
        for (int element : arr) {
            if (element%2==0) {
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Total odd numbers are :" + odd );
        System.out.println("Total even numbers are :" +even);
    }
}
