package org.apache.ftpserver.command.impl;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class MD5 extends AbstractCommand {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final a LOG = b.i(MD5.class);

    public static char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i7 = 0;
        for (byte b7 : bArr) {
            int i8 = i7 + 1;
            char[] cArr2 = DIGITS;
            cArr[i7] = cArr2[(b7 & 240) >>> 4];
            i7 += 2;
            cArr[i8] = cArr2[b7 & 15];
        }
        return cArr;
    }

    private String md5(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        DigestInputStream digestInputStream = new DigestInputStream(inputStream, MessageDigest.getInstance("MD5"));
        byte[] bArr = new byte[1024];
        for (int i7 = digestInputStream.read(bArr); i7 > -1; i7 = digestInputStream.read(bArr)) {
        }
        return new String(encodeHex(digestInputStream.getMessageDigest().digest()));
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws Throwable {
        FtpFile file;
        ftpIoSession.resetState();
        boolean zEquals = "MMD5".equals(ftpRequest.getCommand());
        String argument = ftpRequest.getArgument();
        if (argument == null || argument.trim().length() == 0) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "MD5.invalid", null));
            return;
        }
        String[] strArrSplit = zEquals ? argument.split(",") : new String[]{argument};
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            String strTrim = strArrSplit[i7].trim();
            InputStream inputStreamCreateInputStream = null;
            try {
                file = ftpIoSession.getFileSystemView().getFile(strTrim);
            } catch (Exception e7) {
                this.LOG.debug("Exception getting the file object: " + strTrim, e7);
                file = null;
            }
            if (file == null) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "MD5.invalid", strTrim));
                return;
            }
            if (!file.isFile()) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "MD5.invalid", strTrim));
                return;
            }
            try {
                inputStreamCreateInputStream = file.createInputStream(0L);
                String strMd5 = md5(inputStreamCreateInputStream);
                if (i7 > 0) {
                    sb.append(SearchAddress.SEPARATOR);
                }
                boolean z6 = strTrim.indexOf(32) >= 0;
                if (z6) {
                    sb.append('\"');
                }
                sb.append(strTrim);
                if (z6) {
                    sb.append('\"');
                }
                sb.append(' ');
                sb.append(strMd5);
                IoUtils.close(inputStreamCreateInputStream);
            } catch (NoSuchAlgorithmException e8) {
                InputStream inputStream = inputStreamCreateInputStream;
                try {
                    this.LOG.debug("MD5 algorithm not available", e8);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 502, "MD5.notimplemened", null));
                    IoUtils.close(inputStream);
                } catch (Throwable th) {
                    th = th;
                    inputStreamCreateInputStream = inputStream;
                    IoUtils.close(inputStreamCreateInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                IoUtils.close(inputStreamCreateInputStream);
                throw th;
            }
        }
        if (zEquals) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 252, "MMD5", sb.toString()));
        } else {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 251, "MD5", sb.toString()));
        }
    }
}
