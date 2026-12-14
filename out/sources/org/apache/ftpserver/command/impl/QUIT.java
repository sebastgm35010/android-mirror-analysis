package org.apache.ftpserver.command.impl;

import androidx.work.WorkRequest;
import i6.a;
import i6.b;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class QUIT extends AbstractCommand {
    private final a LOG = b.i(QUIT.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws IOException {
        ftpIoSession.resetState();
        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION, "QUIT", null));
        this.LOG.debug("QUIT received, closing session");
        ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
        ftpIoSession.getDataConnection().closeDataConnection();
    }
}
