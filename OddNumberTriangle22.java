package PatternPrinting04;
import java.util.Scanner;
public class OddNumberTriangle22 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            //int a=1;
            for(int j=1;j<=i;j++){
                    System.out.print((2*j-1)+" ");
               // System.out.println(a+" ");
                   //a+= 2;
            }
            System.out.println();
        }
    }
}
