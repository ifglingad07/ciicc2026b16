public class StrReverse {
    public static void main(String[] args) {
        String str = "better";
        String sRev="";
        for (int i=str.length()-1; i >=0; i--){
            sRev += str.charAt(i);
        }
    if (str.equalsIgnoreCase(sRev)) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
     }
}
