public class AddBinary {
    public static void main(String[] args) {
        System.out.println(addB("1011","101"));
    }
    static String addB(String a,String b){
        int n=Math.max(a.length(), b.length());
        // pad with leading zero.
        while(a.length()<n) a="0"+a;
        while(b.length()<n) b="0"+b;
        String ans="";
        int carry=0;

        for(int i=n-1;i>=0;i--){
            int sum=(a.charAt(i)-'0')+(b.charAt(i)-'0')+carry;
            ans=(sum%2)+ans;
            carry=sum/2;
        }
        if(carry==1) ans="1"+ans;
        return ans;
    }
}
