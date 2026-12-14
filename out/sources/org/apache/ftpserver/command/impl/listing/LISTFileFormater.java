package org.apache.ftpserver.command.impl.listing;

import java.util.Arrays;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.util.DateUtils;

/* JADX INFO: loaded from: classes8.dex */
public class LISTFileFormater implements FileFormater {
    private static final char DELIM = ' ';
    private static final char[] NEWLINE = {'\r', '\n'};

    private String getLastModified(FtpFile ftpFile) {
        return DateUtils.getUnixDate(ftpFile.getLastModified());
    }

    private String getLength(FtpFile ftpFile) {
        String strValueOf = String.valueOf(ftpFile.isFile() ? ftpFile.getSize() : 0L);
        if (strValueOf.length() > 12) {
            return strValueOf;
        }
        return "            ".substring(0, 12 - strValueOf.length()) + strValueOf;
    }

    private char[] getPermission(FtpFile ftpFile) {
        char[] cArr = new char[10];
        Arrays.fill(cArr, '-');
        cArr[0] = ftpFile.isDirectory() ? 'd' : '-';
        cArr[1] = ftpFile.isReadable() ? 'r' : '-';
        cArr[2] = ftpFile.isWritable() ? 'w' : '-';
        cArr[3] = ftpFile.isDirectory() ? 'x' : '-';
        return cArr;
    }

    @Override // org.apache.ftpserver.command.impl.listing.FileFormater
    public String format(FtpFile ftpFile) {
        return getPermission(ftpFile) + DELIM + DELIM + DELIM + String.valueOf(ftpFile.getLinkCount()) + DELIM + ftpFile.getOwnerName() + DELIM + ftpFile.getGroupName() + DELIM + getLength(ftpFile) + DELIM + getLastModified(ftpFile) + DELIM + ftpFile.getName() + NEWLINE;
    }
}
