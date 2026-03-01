import java.util.*;
import java.lang.*;

class perfect
{
    public static void main(String arg[])
    {
        int n,sum=0,num,i;

        Scanner s=new Scanner(System.in);
        System.out.println("Enter the number");
        num = s.nextInt();
        for(i=1;i<=num/2;i++)
        {
            if(num%i==0){
                sum += i;
            }
        }
        if(sum==num){
            System.out.print("The given number is Perfect Number");
        }
        else{
            System.out.print("Not a pn");
        }
    }
}