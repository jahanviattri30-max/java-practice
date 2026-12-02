package Chapter6;

public class Ques1 {
    public static void main(String[] args) {
        float [] no = {12.3f,33.5f,110.f,56.4f,44.0f};
        float sum =0;
        for (int i=0;i<no.length; i++) {
            sum = sum +no[i];
            
        }
        System.out.println("The sum of the numbers is :" + sum);
    }
}
