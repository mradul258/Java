package Strings;
import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Boolean isPalindrome = true;

        int i=0,j=str.length()-1;
        while(i <= j){
            if(str.charAt(i) == str.charAt(j)){
                i++;
                j--;
            }else{
                isPalindrome = false;
                break;
            }
        }
        if(isPalindrome)System.out.println("No. is Palindrome");
        else System.out.println("No. is not Palindrome");
        
        
    }
}
