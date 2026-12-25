public class AddBinary {
    public static void main(String[] args) {
        System.out.println(addBinary("1011", "101"));
    }

    public static java.lang.String addBinary(java.lang.String a, java.lang.String b) {
        int n = Math.max(a.length(), b.length());

        // Pad shorter binary string with leading zeroes.
        while (a.length() < n) {
            a = "0" + a;
        }
        while (b.length() < n) {
            b = "0" + b;
        }

        StringBuilder ans = new StringBuilder();
        int carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            ans.insert(0, sum % 2);
            carry = sum / 2;
        }

        if (carry == 1) {
            ans.insert(0, '1');
        }

        return ans.toString();
    }
}
