package Chapter6;

public class practice {
    public static void main(String[] args) {
        //ONE DIMENSIONAL ARRAY
        //System.out.println("1-D ARRAY");
        //int[] abc = {100,90,200,300,40};
        //for (int i=0; i<abc.length; i++) {
          //  System.out.println(abc[i]);
        //}

        //2 DIMENSIONAL ARRAY
        System.out.println("2-D ARRAY");
        System.out.println("Example 1 =");
        int[][] arr = new int[3][3];
        arr [0][0]= 101;
        arr [0][1]= 102;
        arr [0][2]= 103;
        arr [1][0]= 104;
        arr [1][1]= 105;
        arr [1][2]= 106;
        arr [2][0]= 107;
        arr [2][1]= 108;
        arr [2][2]= 109;
        for (int i=0; i<arr.length;i++) {
            for (int j=0; j<arr[i].length;j++) {
                System.out.print(arr[i][j]);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
        System.out.println("\n");
        System.out.println("Example 2=");
        int[][] abc = new int[3][2];
        abc[0][0] = 1;
        abc[0][1] = 2;
        abc[1][0] = 3;
        abc[1][1] = 4;
        abc[2][0] = 5;
        abc[2][1] = 6;
        for (int i=0; i<abc.length;i++) {
            for (int j=0; j<abc[i].length;j++) {
                System.out.print(abc[i][j]);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
      


    }
}
