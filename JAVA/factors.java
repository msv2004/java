import java.util.*;
import java.lang.*;
class factors
{
    public static void main(String arg[]){
        int c=0;int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        n=sc.nextInt();
        for(int i=1;i<=n;i++){
            if(n%i==0)
            {
                c=c+1;
            }
        }
        System.out.println(c);
    }
}