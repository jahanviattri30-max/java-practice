package Chapter7;

public class methodsintro {
    static int logic(int a,int b){        //  *STATIC*
    //int logic(int a,int b){             //  *NON STATIC*
        int c;
        if (a>b) {
            c= a+b;
        }
        else {
            c=a-b;
        }
        return c;
    }
    public static void main(String[] args) {
        int x=5;
        int y=2;
        int z;
        z=logic(x,y);                   //static syntax
        //methodsintro obj=new methodsintro();        //non stattic synatx
        //z=obj.logic(x,y);
       
       System.out.println(z);
    }
}
