package org.apache.ftpserver.ftplet;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultFtpReply implements FtpReply {
    private static final String CRLF = "\r\n";
    private int code;
    private String message;
    private long sentTime;

    public DefaultFtpReply(int i7, String str) {
        this.sentTime = 0L;
        this.code = i7;
        this.message = str;
        this.sentTime = System.currentTimeMillis();
    }

    private boolean isDigit(char c7) {
        return c7 >= '0' && c7 <= '9';
    }

    @Override // org.apache.ftpserver.ftplet.FtpReply
    public int getCode() {
        return this.code;
    }

    @Override // org.apache.ftpserver.ftplet.FtpReply
    public String getMessage() {
        return this.message;
    }

    @Override // org.apache.ftpserver.ftplet.FtpReply
    public long getSentTime() {
        return this.sentTime;
    }

    @Override // org.apache.ftpserver.ftplet.FtpReply
    public boolean isPositive() {
        return this.code < 400;
    }

    @Override // org.apache.ftpserver.ftplet.FtpReply
    public String toString() {
        int code = getCode();
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        StringBuilder sb = new StringBuilder();
        String strReplace = message.replace("\r", "");
        if (strReplace.endsWith("\n")) {
            strReplace = strReplace.substring(0, strReplace.length() - 1);
        }
        String[] strArrSplit = strReplace.split("\n");
        if (strArrSplit.length == 1) {
            sb.append(code);
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(strReplace);
            sb.append("\r\n");
        } else {
            sb.append(code);
            sb.append("-");
            int i7 = 0;
            while (i7 < strArrSplit.length) {
                String str = strArrSplit[i7];
                int i8 = i7 + 1;
                if (i8 == strArrSplit.length) {
                    sb.append(code);
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                if (i7 > 0 && i8 < strArrSplit.length && str.length() > 2 && isDigit(str.charAt(0)) && isDigit(str.charAt(1)) && isDigit(str.charAt(2))) {
                    sb.append("  ");
                }
                sb.append(str);
                sb.append("\r\n");
                i7 = i8;
            }
        }
        return sb.toString();
    }

    public DefaultFtpReply(int i7, String[] strArr) {
        this.sentTime = 0L;
        this.code = i7;
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append('\n');
        }
        this.message = sb.toString();
        this.sentTime = System.currentTimeMillis();
    }
}
