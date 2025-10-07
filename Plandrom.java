import java.util.Scanner;
class Plandrom{ 
    public static void main(String args[]) { 
       String str="abcba";

       int start=0;
       int right=str.length()-1;

       while(start<right){
        if(str.charAt(start)!=str.charAt(right)){
            System.out.println("not palindrom");
            return;
        }
        start++;
        right--;
       }
       System.out.println("palindrom");
    }
}
