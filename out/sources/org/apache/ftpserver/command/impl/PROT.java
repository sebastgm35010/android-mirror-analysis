package org.apache.ftpserver.command.impl;

import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerDataConnectionFactory;
import org.apache.ftpserver.ssl.SslConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class PROT extends AbstractCommand {
    private SslConfiguration getSslConfiguration(FtpIoSession ftpIoSession) {
        SslConfiguration sslConfiguration = ftpIoSession.getListener().getDataConnectionConfiguration().getSslConfiguration();
        return sslConfiguration == null ? ftpIoSession.getListener().getSslConfiguration() : sslConfiguration;
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        if (argument == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "PROT", null));
            return;
        }
        String upperCase = argument.toUpperCase();
        ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
        if (upperCase.equals("C")) {
            dataConnection.setSecure(false);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "PROT", null));
        } else if (!upperCase.equals("P")) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "PROT", null));
        } else if (getSslConfiguration(ftpIoSession) == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 431, "PROT", null));
        } else {
            dataConnection.setSecure(true);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "PROT", null));
        }
    }
}
