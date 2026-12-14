package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.command.Command;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class SITE extends AbstractCommand {
    private final a LOG = b.i(SITE.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        String argument = ftpRequest.getArgument();
        if (argument != null) {
            int iIndexOf = argument.indexOf(32);
            if (iIndexOf != -1) {
                argument = argument.substring(0, iIndexOf);
            }
            argument = argument.toUpperCase();
        }
        String str = argument;
        if (str == null) {
            ftpIoSession.resetState();
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "SITE", null));
            return;
        }
        Command command = ftpServerContext.getCommandFactory().getCommand("SITE_" + str);
        try {
            if (command != null) {
                command.execute(ftpIoSession, ftpServerContext, ftpRequest);
            } else {
                ftpIoSession.resetState();
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 502, "SITE", str));
            }
        } catch (Exception e7) {
            this.LOG.f("SITE.execute()", e7);
            ftpIoSession.resetState();
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 500, "SITE", null));
        }
    }
}
