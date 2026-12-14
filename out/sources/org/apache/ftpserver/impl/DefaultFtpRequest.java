package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.FtpRequest;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultFtpRequest implements FtpRequest {
    private final String argument;
    private final String command;
    private final String line;
    private final long receivedTime = System.currentTimeMillis();

    public DefaultFtpRequest(String str) {
        String strTrim = str.trim();
        this.line = strTrim;
        int iIndexOf = strTrim.indexOf(32);
        this.command = parseCmd(strTrim, iIndexOf);
        this.argument = parseArg(strTrim, iIndexOf);
    }

    private String parseArg(String str, int i7) {
        if (i7 == -1) {
            return null;
        }
        String strSubstring = this.line.substring(i7 + 1);
        if (strSubstring.equals("")) {
            return null;
        }
        return strSubstring;
    }

    private String parseCmd(String str, int i7) {
        String upperCase = i7 != -1 ? this.line.substring(0, i7).toUpperCase() : this.line.toUpperCase();
        return (upperCase.length() <= 0 || upperCase.charAt(0) != 'X') ? upperCase : upperCase.substring(1);
    }

    @Override // org.apache.ftpserver.ftplet.FtpRequest
    public String getArgument() {
        return this.argument;
    }

    @Override // org.apache.ftpserver.ftplet.FtpRequest
    public String getCommand() {
        return this.command;
    }

    @Override // org.apache.ftpserver.ftplet.FtpRequest
    public long getReceivedTime() {
        return this.receivedTime;
    }

    @Override // org.apache.ftpserver.ftplet.FtpRequest
    public String getRequestLine() {
        return this.line;
    }

    @Override // org.apache.ftpserver.ftplet.FtpRequest
    public boolean hasArgument() {
        return getArgument() != null;
    }

    public String toString() {
        return getRequestLine();
    }
}
