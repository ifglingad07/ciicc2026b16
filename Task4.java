import java.util.Scanner;
public class Task4{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String sInput = input.nextLine();
        StringBuilder strWord = new StringBuilder();
       strWord.append(sInput);
       //StringBuilder strRev = new StringBuilder();
       //strRev = strRev.append(strWord);
       strWord.reverse();
        System.out.println(strWord.equals(sInput)? "Palindrome":"Not Palindrome");
        
    }
}