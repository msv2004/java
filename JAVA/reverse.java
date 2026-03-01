import java.util.*;
import java.lang.*;
class reverse{
    public static void main(String arg[]){
        String data,datatemp="";
        int i;
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a string");
        data=s.nextLine();
        for(i=data.length()-1;i>=0;i--){
            datatemp=datatemp+data.charAt(i);
        }
        System.out.println("The reversed string\n" +datatemp);
    }
}