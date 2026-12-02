package Chapter7;

public class Varargs {
   static int answer(int ...arr){
    int multi=1;
    for (int element : arr) {
        multi=multi*element;
    }
    return multi;
   }
   public static void main(String[] args) {
    System.out.println("The answer after multiplication of the numbers is :"+ answer(2,3,4,5,6,7,8,9,10));
   }
}
