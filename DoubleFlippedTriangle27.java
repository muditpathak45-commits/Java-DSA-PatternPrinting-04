package PatternPrinting04;
import java.util.Scanner;
public class DoubleFlippedTriangle27 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){       // Row print karne ke liye
            for(int j=1;j<=i;j++){  // space parint karne ke liye
                System.out.print("  ");
            }
            for(int k=1;k<=n-i+1;k++){  // star print karne ke liye
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
