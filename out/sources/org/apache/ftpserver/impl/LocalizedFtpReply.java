package org.apache.ftpserver.impl;

import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;

/* JADX INFO: loaded from: classes8.dex */
public class LocalizedFtpReply extends DefaultFtpReply {
    public LocalizedFtpReply(int i7, String str) {
        super(i7, str);
    }

    public static LocalizedFtpReply translate(FtpIoSession ftpIoSession, FtpRequest ftpRequest, FtpServerContext ftpServerContext, int i7, String str, String str2) {
        return new LocalizedFtpReply(i7, FtpReplyTranslator.translateMessage(ftpIoSession, ftpRequest, ftpServerContext, i7, str, str2));
    }
}
