import java.util.Scanner;
class armstrong{
    public static void main(String[] args) {
        int num, temp, rem, result=0, n=0;
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the numb:");
        num=s.nextInt();
        temp=num;

        // Count number of digits
        while(temp!=0){
            n++;
            temp/=10;
        }

        temp=num;
        result=0;
        while(temp!=0){
            rem=temp%10;
            result += Math.pow(rem, n);
            temp/=10;
        }
        if(num==result){
            System.out.print("It is an Armstrong number");
        }
        else{
            System.out.print("Not an Armstrong number");
        }
    }
}