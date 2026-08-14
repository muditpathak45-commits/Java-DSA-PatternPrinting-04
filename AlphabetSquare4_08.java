package PatternPrinting04;
import java.util.Scanner;
public class AlphabetSquare4_08 {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.print("Enter number:");
        int n= sc.nextInt();
        for(int j=1;j<=n;j++){
            System.out.print('a'+" ");
        }
        System.out.println();

        for(int i=2;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }
}
