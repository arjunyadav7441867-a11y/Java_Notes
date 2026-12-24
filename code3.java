import java.util.Scanner;

public class code3{
    public static void main(String[] args){
        System.out.println("Demonstrating number to binary froam.");
        System.out.print("Enter a number:");
        Scanner in= new Scanner(System.in);
        int num=in.nextInt();
        System.out.print("binary from of number:"+b_num(num));
        in.close();
    }
    private static int b_num(int num){
        if(num==0){
            return 0;
        }
        int bnum=0;
        while(num>0){
            bnum = bnum * 10 + (num % 2);
            num=num/2;
        }
        return bnum;
    }
}