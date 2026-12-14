package t3;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f60218a = Arrays.asList('0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'B', 'C', 'D', 'E', 'F', 'G', 'J', 'K', 'L', 'M', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z');

    public static String a(String str) {
        String strSubstring;
        String strSubstring2;
        if (str == null) {
            h.b("key is null");
            return "";
        }
        int length = str.length();
        if (length <= 3) {
            strSubstring = str;
            strSubstring2 = "";
        } else {
            strSubstring = str.substring(0, 3);
            strSubstring2 = length <= 7 ? str.substring(3) : str.substring(3, 7);
        }
        String strC = c(strSubstring, '_');
        String strC2 = c(strSubstring2, '_');
        String strB = b(strC);
        String strB2 = b(strC2);
        if (strB.length() < 4) {
            strB = "00000000".substring(0, 4 - strB.length()) + strB;
        }
        if (strB2.length() < 6) {
            strB2 = "00000000".substring(0, 6 - strB2.length()) + strB2;
        }
        char[] cArr = {strB.charAt(0), strB2.charAt(0), strB.charAt(1), strB2.charAt(1), strB2.charAt(2), strB2.charAt(3), strB.charAt(2), strB2.charAt(4), strB2.charAt(5), strB.charAt(3)};
        int i7 = 0;
        for (int i8 = 0; i8 < 10 && cArr[i8] == '0'; i8++) {
            i7++;
        }
        String strValueOf = String.valueOf(cArr, i7, 10 - i7);
        try {
            h.b("finalStr1 = " + strValueOf);
            String strValueOf2 = String.valueOf(Long.parseLong(strValueOf) - 1234567890);
            h.b("finalStr2 = " + strValueOf2);
            return strValueOf2;
        } catch (NumberFormatException e7) {
            h.b(e7.toString());
            return "";
        }
    }

    private static String b(String str) {
        h.a("str = " + str);
        int iIndexOf = 0;
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            List list = f60218a;
            if (!list.contains(Character.valueOf(cCharAt))) {
                return "";
            }
            iIndexOf = (int) (((double) iIndexOf) + (((double) list.indexOf(Character.valueOf(cCharAt))) * Math.pow(32.0d, (str.length() - i7) - 1)));
        }
        return String.valueOf(iIndexOf);
    }

    public static String c(String str, char c7) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i7 = 0;
        while (i7 < length && str.charAt(i7) == c7) {
            i7++;
        }
        while (i7 < length && str.charAt(length - 1) == c7) {
            length--;
        }
        return (i7 > 0 || length < str.length()) ? str.substring(i7, length) : str;
    }
}
