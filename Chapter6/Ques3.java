    package Chapter6;

    public class Ques3 {
        public static void main(String[] args) {
            float [] marks =new float[5];
            marks[0]=100f;
            marks[1]=45f;
            marks[2]=67f;
            marks[3]=78f;
            marks[4]=90f;
            float sum=0;
            float avg=0;
            for (float element : marks) {
                sum= sum + element;
            }
            avg = sum/marks.length;
            System.out.println("The average marks in physics are :"+avg );
        }
    }
