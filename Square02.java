package PatternPrinting04;
import java.util.Scanner;
public class Square02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row:");
        int row=sc.nextInt();
        System.out.print("Enter col:");
        int col=sc.nextInt();
        for(int i=1;i<=row;i++){       //  kitni line hogi
            for(int j=1;j<=col;j++){  //har line me kitna print hoga
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
