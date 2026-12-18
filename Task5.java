import java.util.*;
public class Task5 {
       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int aNumbers[] = new int[3];
        
        for(int i=0; i < 3; i++){
            int iInput = input.nextInt();
            aNumbers[i]=iInput;
        };
        
        int xNumbers[] = aNumbers;
        Arrays.sort(aNumbers);
        int i = aNumbers[0];
        int isEqual = 0;
            for (int x : xNumbers){
                if (i==x) isEqual++; 
            };
            if (isEqual == 3) System.out.println("Numbers are equal.");            
            else System.out.println("Largest number: " + aNumbers[2]);            
          };
        
    }

