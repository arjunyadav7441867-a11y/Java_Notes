package Recursion;
public class R_rev {
    public static void main(String[] args) {
        System.out.print(palin(98789));
    }
    // static String rev(int n){
    //     if(n==0){
    //         return "";
    //     }
    //     return n%10+rev(n/10) +"";
    // } 
    static int rev(int n){
        int digit=(int)(Math.log10(n))+1;
        return helper(n,digit);
    }
    static int helper(int n,int digit){
        if(n%10==n){
            return n;
        }
        int rem=n%10;
        return rem*(int)(Math.pow(10,digit-1)) + helper(n/10, digit-1);
    }

    static boolean palin(int n){
        return (n==rev(n));
    }
}
