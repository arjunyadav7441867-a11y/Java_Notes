package Recursion;

public class String {
    public static void main(java.lang.String[] args) {
        //skip("", "ahrvakagaf");
        // System.out.print(skip("avvasjgfuaaaa"));
        System.out.print(skipApple("avvasjapplegfu"));
    }

    static void skip(java.lang.String p, java.lang.String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if (ch == 'a' || ch == 'A') {
            skip(p, up.substring(1));
        } else {
            skip(p + ch, up.substring(1));
        }
    }

    static java.lang.String skip(java.lang.String up) {
        if (up.isEmpty()) {
            return "";
        }
        char ch = up.charAt(0);
        if (ch == 'a' || ch == 'A') {
            return skip(up.substring(1));
        } else {
            return ch + skip(up.substring(1));
        }
    }
    static java.lang.String skipApple(java.lang.String up) {
        if (up.isEmpty()) {
            return "";
        }
        char ch = up.charAt(0);
        if (up.startsWith("apple")) {
            return skipApple(up.substring(5));
        } else {
            return ch + skipApple(up.substring(1));
        }
    }
}
