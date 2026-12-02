package Chapter5;

public class practice2 {
    public static void main(String[] args) {
        int n=6;
        int i;
        //for (int i = 0; i<=n; i++) {
           // System.out.println(i);
          //  if (i==5) {
           //     break;
          //  }
       // }
        for (i=0; i<=n; i++) {
            if (i==2) {
                System.out.println("Ending the loop");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great ");
        }
        }

    }

