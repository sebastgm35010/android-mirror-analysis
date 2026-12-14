package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.FileActionFtpReply;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpRequest;

/* JADX INFO: loaded from: classes8.dex */
public class LocalizedFileActionFtpReply extends LocalizedFtpReply implements FileActionFtpReply {
    private final FtpFile file;

    public LocalizedFileActionFtpReply(int i7, String str, FtpFile ftpFile) {
        super(i7, str);
        this.file = ftpFile;
    }

    public static LocalizedFileActionFtpReply translate(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2, FtpFile ftpFile) {
        return new LocalizedFileActionFtpReply(i7, FtpReplyTranslator.translateMessage(ftpIoSession, ftpRequest, ftpServerContext, i7, str, str2), ftpFile);
    }

    @Override // org.apache.ftpserver.ftplet.FileActionFtpReply
    public FtpFile getFile() {
        return this.file;
    }
}
