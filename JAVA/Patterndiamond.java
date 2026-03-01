import java.util.*;
class Patterndiamond{
    public static void main(String [] args){
        int n;
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the n value:");
        n=s.nextInt();
        for(int i=0;i<n;i++){
        for(int j=0;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
        }
for(int i=n-1;i>0;i--){
    for(int j=0;j<i;j++){
        System.out.print("*");
    }
    System.out.println();
}
}
}