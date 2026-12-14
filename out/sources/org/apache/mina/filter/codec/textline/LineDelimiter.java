package org.apache.mina.filter.codec.textline;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class LineDelimiter {
    public static final LineDelimiter AUTO;
    public static final LineDelimiter CRLF;
    public static final LineDelimiter DEFAULT;
    public static final LineDelimiter MAC;
    public static final LineDelimiter NUL;
    public static final LineDelimiter UNIX;
    public static final LineDelimiter WINDOWS;
    private final String value;

    static {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new PrintWriter((OutputStream) byteArrayOutputStream, true).println();
        DEFAULT = new LineDelimiter(new String(byteArrayOutputStream.toByteArray()));
        AUTO = new LineDelimiter("");
        LineDelimiter lineDelimiter = new LineDelimiter(HttpProxyConstants.CRLF);
        CRLF = lineDelimiter;
        UNIX = new LineDelimiter("\n");
        WINDOWS = lineDelimiter;
        MAC = new LineDelimiter("\r");
        NUL = new LineDelimiter("\u0000");
    }

    public LineDelimiter(String str) {
        if (str == null) {
            throw new IllegalArgumentException("delimiter");
        }
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LineDelimiter) {
            return this.value.equals(((LineDelimiter) obj).value);
        }
        return false;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        if (this.value.length() == 0) {
            return "delimiter: auto";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("delimiter:");
        for (int i7 = 0; i7 < this.value.length(); i7++) {
            sb.append(" 0x");
            sb.append(Integer.toHexString(this.value.charAt(i7)));
        }
        return sb.toString();
    }
}
