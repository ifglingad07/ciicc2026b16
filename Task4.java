import java.util.Scanner;
public class Task4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String sInput = input.nextLine();
        
        StringBuilder strRev = new StringBuilder();
        
        String sWord = strRev.append(sInput).toString();
       strRev.reverse();
    
       System.out.println(strRev.toString().equals(sWord.toString())? "Palindrome":"Not Palindrome");
        
    }
}