package org.apache.ftpserver.command.impl;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class MODE extends AbstractCommand {
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws IOException {
        ftpIoSession.resetState();
        if (!ftpRequest.hasArgument()) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MODE", null));
            return;
        }
        char upperCase = Character.toUpperCase(ftpRequest.getArgument().charAt(0));
        if (upperCase == 'S') {
            ftpIoSession.getDataConnection().setZipMode(false);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "MODE", ExifInterface.LATITUDE_SOUTH));
        } else if (upperCase != 'Z') {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "MODE", null));
        } else {
            ftpIoSession.getDataConnection().setZipMode(true);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "MODE", "Z"));
        }
    }
}
