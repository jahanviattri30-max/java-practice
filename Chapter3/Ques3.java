package Chapter3;

public class Ques3 {
    public static void main(String[] args) {
        
    
    String letter = "Dear <|name|>, Thanks a lot";
    String ModiLetter = letter.replace("<|name|>", "Jahanvi");
    System.out.println(ModiLetter);
    }
}
