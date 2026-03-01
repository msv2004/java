import java.util.Scanner;
class perfect{
    public static void main(String [] args)
    {
        int num;
        Scanner z=new Scanner(System.in);
        System.out.print("enter the num:");
        num=z.nextInt();
        double k=Math.sqrt(num);
        if(k==(int)k){
            System.out.print("It is a perfect:");
        }
        else{
            System.out.print("It is not a perfect :");
        }
    }
}