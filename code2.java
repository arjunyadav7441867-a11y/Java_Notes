public class code2 {
    public static void main(String[] args) {
        int[] arr={1,3,4,2,4,1,7,9,2,7,3};
        System.out.println(ans(arr));
    }

    private static int ans(int[] arr){
        int unique=0;
        for(int n:arr){
            unique^=n;
        }
        return unique;
    }
}
