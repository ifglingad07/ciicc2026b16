import java.util.Scanner;
public class Task4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String sWord = input.nextLine();
    
       StringBuilder strWord = new StringBuilder();
       strWord.append(sWord);
       StringBuilder strRev = new StringBuilder();
       strRev = strRev.append(strWord);
       strWord.reverse();
        System.out.println(strRev.equals(strWord)? "Palindrome":"Not Palindrome");
        
    }
}