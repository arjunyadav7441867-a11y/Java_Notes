package Recursion;
public class R_product {
    public static void main(String[] args) {
        System.out.println(product(100,5));
    }
    // this is example of product with out using * eg 5*2:5+5=10
    static int product(int x,int y){
        if(y>x){
            return product(y, x);
        } else if (y!=0) {
            return x+product(x, y-1);
        }
        return 0;
    }
}
