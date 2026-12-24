import java.util.ArrayList;

public class Maze {
    public static void main(String[] args) {
        // System.out.println(countP(4, 4));
        System.out.println(Path("", 3, 3));
        System.out.println(PathD("", 3, 3));
    }
    static  int countP(int r ,int c){
        if(r==1 || c==1){
            return 1;
        }
        int left=countP(r-1, c);
        int rigth=countP(r, c-1);     
        return left+rigth;
    }
    static ArrayList<String> Path(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list; 
        }
        ArrayList<String> list = new ArrayList<>();
        if(r>1){
            list.addAll(Path(p+"V", r-1, c));
        }
        if (c>1) {
            list.addAll(Path(p+"H", r, c-1));
        }
        return list;
    }
    // including dignal path
    static ArrayList<String> PathD(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1 && c>1){
            list.addAll(PathD(p+"D", r-1, c-1));
        }
        if(r>1){
            list.addAll(PathD(p+"V", r-1, c));
        }
        if (c>1) {
            list.addAll(PathD(p+"H", r, c-1));
        }
        return list;
    }
}
