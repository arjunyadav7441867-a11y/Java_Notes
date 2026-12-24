import java.lang.Math;
public class num_of_digits {
    public static void main(String[] args) {
        int n=17;
        // int count=0;
        // while(n>0){
        //     n=n>>1;
        //     count+=1;
        // }
        // System.out.print(count);
        int ans = (int)(Math.log(n) / Math.log(2)) + 1;
        System.out.println(ans);
    }
}
