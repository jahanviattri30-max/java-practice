package Chapter5;

public class first {
    public static void main(String[] args) {
        //NORMAL//
       System.out.println("1");
        System.out.println("2");
        System.out.println("3");

        //WHILE LOOP//  
        System.out.println("Using while loop:");
        int a=100;
        while (a<=150) {
            System.out.println(a);
          a++;
        }

        //DO-WHILE LOOP//
        System.out.println("Using do-while loop :");
        int c= 3;
        do{
            System.out.println(c);
            c++;
        }while(c<11);
  
    }
}
