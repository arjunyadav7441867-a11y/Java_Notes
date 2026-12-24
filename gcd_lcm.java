package Recursion;
public class gcd_lcm {
    public static void main(String[] args) {
        System.out.print(lcm(4,8));
    }
    static int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a,a);
    }
    static int lcm(int a,int b){
        return a*b/gcd(a, b);
    }
}
