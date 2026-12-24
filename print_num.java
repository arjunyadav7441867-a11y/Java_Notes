package Recursion;
public class print_num {
    public static void main(String[] args) {
        //print(10);
        printboth(5);
    }
    static void print(int n){
        if(n==0){
            return ;
        }
        System.out.print(n+" ");
        print(n-1);
    }
    static void printrev(int n){
        if(n==0){
            return ;
        }
        printrev(n-1);
        System.out.print(n+" ");
        
    }
    static void printboth(int n){
        if(n==0){
            return ;
        }
        System.out.print(n+" ");
        printboth(n-1);
        System.out.print(n+" "); 
    }
}
