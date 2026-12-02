    package Chapter6;

    public class Ques8 {
        public static void main(String[] args) {
            int [] abc= {10,55,76,67,55,67,80,2};
            boolean sorted = true;
            for (int i=0; i<abc.length-1;i++) {
                if (abc[i]>abc[i+1]) {
                    sorted =false;
                    break;
                }
           }
            if (sorted) {
                System.out.println("The array is sorted");
            }
            else{
                System.out.println("The array is not sorted");
            }
        }
    }
