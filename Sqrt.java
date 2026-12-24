public class Sqrt {
    public static void main(String[] args) {
        int num=99;
        int p=3;
        System.out.printf("root is :%.3f", root(num,p));
    }
    static double root(int num,int p){
        int s=0;
        int e=num;
        //Binary search for the integer part
        while (s<=e) {
            int m=s+(e-s)/2;
            if(m*m==num){
                return m;
            }
            if(m*m>num){
                e=m-1;
            }else{
                s=m+1;
            }   
        }
        // Start decimal search from 'e' (the integer floor), not 0.0!
        double dec = e;
        double incr=0.1;
            for(int i=0;i<p;i++){
                while (dec*dec<=num) {
                    dec+=incr;
                }
                dec-=incr;
                incr/=10;
            }
            return dec;
    }
}
