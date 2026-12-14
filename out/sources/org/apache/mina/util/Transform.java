package org.apache.mina.util;

import java.io.IOException;
import java.io.LineNumberReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class Transform {
    private static final String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    private static final String CDATA_END = "]]>";
    private static final int CDATA_END_LEN = 3;
    private static final String CDATA_PSEUDO_END = "]]&gt;";
    private static final String CDATA_START = "<![CDATA[";

    public static void appendEscapingCDATA(StringBuffer stringBuffer, String str) {
        if (str != null) {
            int iIndexOf = str.indexOf(CDATA_END);
            if (iIndexOf < 0) {
                stringBuffer.append(str);
                return;
            }
            int i7 = 0;
            while (iIndexOf > -1) {
                stringBuffer.append(str.substring(i7, iIndexOf));
                stringBuffer.append(CDATA_EMBEDED_END);
                i7 = CDATA_END_LEN + iIndexOf;
                if (i7 >= str.length()) {
                    return;
                } else {
                    iIndexOf = str.indexOf(CDATA_END, i7);
                }
            }
            stringBuffer.append(str.substring(i7));
        }
    }

    public static String escapeTags(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.indexOf(34) == -1 && str.indexOf(38) == -1 && str.indexOf(60) == -1 && str.indexOf(62) == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 6);
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt > '>') {
                sb.append(cCharAt);
            } else if (cCharAt == '<') {
                sb.append("&lt;");
            } else if (cCharAt == '>') {
                sb.append("&gt;");
            } else if (cCharAt == '&') {
                sb.append("&amp;");
            } else if (cCharAt == '\"') {
                sb.append("&quot;");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String[] getThrowableStrRep(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(stringWriter.toString()));
        ArrayList arrayList = new ArrayList();
        try {
            for (String line = lineNumberReader.readLine(); line != null; line = lineNumberReader.readLine()) {
                arrayList.add(line);
            }
        } catch (IOException e7) {
            arrayList.add(e7.toString());
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
