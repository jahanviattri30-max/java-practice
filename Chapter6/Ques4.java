package Chapter6;

public class Ques4 {
    public static void main(String[] args) {
        int [][] mat1 ={
            {1,2,3},
            {4,5,6}
        };
        int [][] mat2 ={
            {6,7,8},
            {8,9,10}
        };
        int [][] addition = new int[2][3];
        for (int i=0;i<mat1.length;i++) {
            for (int j=0; j<mat1[i].length;j++) {
               addition[i][j] = mat1[i][j]+mat2[i][j];            
            }
        }
        System.out.println("The final matrix is :");
        for (int i=0;i<addition.length;i++) {
            for (int j=0; j<addition[i].length;j++) {
                System.out.print(addition[i][j] +" ");
            }
            System.out.print("\n");
        }
        
    }
}
