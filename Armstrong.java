import java.util.Scanner;
class Armstrong{
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        int num=153;
        int sum=0;
        int digit=0;
        int copy;

        System.out.print("Enter any number: ");
        num = obj.nextInt();
        copy=num;
        while(num>0){
            digit=num%10;
            sum=sum+(digit*digit*digit);
            num=num/10;
        }
        if(sum==copy){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not armstrong");
        }
    }
}