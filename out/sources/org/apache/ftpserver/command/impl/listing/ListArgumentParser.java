package org.apache.ftpserver.command.impl.listing;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes8.dex */
public class ListArgumentParser {
    private static boolean containsPattern(String str) {
        return str.indexOf(42) > -1 || str.indexOf(63) > -1 || str.indexOf(91) > -1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    public static ListArgument parse(String str) {
        String string;
        String string2;
        String strSubstring = "./";
        if (str != null) {
            String strTrim = str.trim();
            StringBuilder sb = new StringBuilder(4);
            StringBuilder sb2 = new StringBuilder(16);
            StringTokenizer stringTokenizer = new StringTokenizer(strTrim, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, true);
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (sb2.length() != 0) {
                    sb2.append(strNextToken);
                } else if (!strNextToken.equals(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                    if (strNextToken.charAt(0) != '-') {
                        sb2.append(strNextToken);
                    } else if (strNextToken.length() > 1) {
                        sb.append(strNextToken.substring(1));
                    }
                }
            }
            string = sb2.length() != 0 ? sb2.toString() : "./";
            string2 = sb.toString();
        } else {
            string = "./";
            string2 = "";
        }
        int iLastIndexOf = string.lastIndexOf(47);
        if (iLastIndexOf == -1) {
            if (!containsPattern(string)) {
                strSubstring = string;
                string = "*";
            }
        } else if (iLastIndexOf != string.length() - 1) {
            int i7 = iLastIndexOf + 1;
            if (containsPattern(string.substring(i7))) {
                String strSubstring2 = string.substring(i7);
                strSubstring = string.substring(0, i7);
                string = strSubstring2;
            } else {
                strSubstring = string;
                string = "*";
            }
            if (containsPattern(strSubstring)) {
                throw new IllegalArgumentException("Directory path can not contain regular expression");
            }
        } else {
            strSubstring = string;
            string = "*";
        }
        if ("*".equals(string) || "".equals(string)) {
            string = null;
        }
        return new ListArgument(strSubstring, string, string2.toCharArray());
    }
}
