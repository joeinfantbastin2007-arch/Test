import java.util.*;
public class Fibbonachi{
    public static void main(){
        Scanner sc=new Scanner(System.in);
        int a=0;
        int b=1;
        int n;
        int i;
        System.out.println("Enter the no of numbers needed for the series");
        n=sc.nextInt();
        
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(i=0;i<n;i++){
            int sum=a+b;
            System.out.print(sum+" ");
            a=b;
            b=sum;
        }
    }
}