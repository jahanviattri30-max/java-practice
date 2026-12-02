package Chapter7;

public class methodoverloading {
    static void abc(){
        System.out.println("Hello Jahanvi");
    }
    static void abc(int a){
        System.out.println("Hello " +a);
    }
    static void abc(int a, int b){
        System.out.println("Hello "+a+" Bye "+b);
    }
    public static void main(String[] args) {
        abc();
        abc(20);
        abc(3000,3000);
    }
}
