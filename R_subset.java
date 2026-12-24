import java.util.ArrayList;

public class R_subset {
    public static void main(String[] args) {
        //subset("", "abc");
        System.out.println(subsetStr("", "abc"));
    }
    static void subset(java.lang.String p, java.lang.String up){
        if(up.isEmpty()){
            System.out.print(p+" ");
            return;
        }
        char ch=up.charAt(0);
        subset(p+ch, up.substring(1));
        subset(p, up.substring(1));
    }
    // to contain in array.
    static ArrayList<String> subsetStr(java.lang.String p, java.lang.String up){
        if(up.isEmpty()){
            ArrayList<String> l= new ArrayList<>();
            l.add(p);
            return l;
        }
        char ch=up.charAt(0);
        ArrayList<String> left= subsetStr(p+ch, up.substring(1));
        ArrayList<String> right=subsetStr(p, up.substring(1));

        left.addAll(right);
        return left;
    }
}
