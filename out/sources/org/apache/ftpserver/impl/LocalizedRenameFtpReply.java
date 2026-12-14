package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.RenameFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class LocalizedRenameFtpReply extends LocalizedFtpReply implements RenameFtpReply {
    private final FtpFile from;
    private final FtpFile to;

    public LocalizedRenameFtpReply(int i7, String str, FtpFile ftpFile, FtpFile ftpFile2) {
        super(i7, str);
        this.from = ftpFile;
        this.to = ftpFile2;
    }

    public static LocalizedRenameFtpReply translate(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2, FtpFile ftpFile, FtpFile ftpFile2) {
        return new LocalizedRenameFtpReply(i7, FtpReplyTranslator.translateMessage(ftpIoSession, ftpRequest, ftpServerContext, i7, str, str2), ftpFile, ftpFile2);
    }

    @Override // org.apache.ftpserver.ftplet.RenameFtpReply
    public FtpFile getFrom() {
        return this.from;
    }

    @Override // org.apache.ftpserver.ftplet.RenameFtpReply
    public FtpFile getTo() {
        return this.to;
    }
}
