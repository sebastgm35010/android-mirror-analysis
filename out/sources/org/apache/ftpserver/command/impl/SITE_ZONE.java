package org.apache.ftpserver.command.impl;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;

/* JADX INFO: loaded from: classes8.dex */
public class SITE_ZONE extends AbstractCommand {
    private static final SimpleDateFormat TIMEZONE_FMT = new SimpleDateFormat("Z");

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        ftpIoSession.write(new DefaultFtpReply(200, TIMEZONE_FMT.format(new Date())));
    }
}
