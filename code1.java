import java.util.Scanner;

public class code1 {
    public static void main(String[] args){
        System.out.println("Enter a number to check a number is odd., by binary method.");
        Scanner scan= new Scanner(System.in);
        int n=scan.nextInt();
        System.out.println(isOdd(n));
        scan.close();

    }
    private static boolean isOdd(int n){
        return (n&1)==1 ; 
    }
}
