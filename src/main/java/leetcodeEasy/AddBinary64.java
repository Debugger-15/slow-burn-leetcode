package leetcodeEasy;

public class AddBinary64 {
    void main() {
       String result = addBinary("11000", "101");
        System.out.println(result);
    }

    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        StringBuffer sb = new StringBuffer();
        while (i >= 0 || j >= 0 || carry == 1) {
            int bitA = 0;
            if (i >= 0) {
                bitA = a.charAt(i) - '0';
                i--;
            }
            int bitB = 0;
            if (j >= 0) {
                bitB = b.charAt(j) - '0';
                j--;
            }
            int sum = bitA + bitB + carry;
            int tmp = sum % 2;
            carry = sum / 2;
            sb.append(tmp);
        }
        return sb.reverse().toString();
    }
}
