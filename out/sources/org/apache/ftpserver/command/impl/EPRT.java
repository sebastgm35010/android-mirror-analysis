package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class EPRT extends AbstractCommand {
    private final a LOG = b.i(EPRT.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws IOException {
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        if (argument == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT", null));
            return;
        }
        DataConnectionConfiguration dataConnectionConfiguration = ftpIoSession.getListener().getDataConnectionConfiguration();
        if (!dataConnectionConfiguration.isActiveEnabled()) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT.disabled", null));
            return;
        }
        try {
            int iIndexOf = argument.indexOf(argument.charAt(0), 3);
            String strSubstring = argument.substring(3, iIndexOf);
            String strSubstring2 = argument.substring(iIndexOf + 1, argument.length() - 1);
            try {
                InetAddress byName = InetAddress.getByName(strSubstring);
                if (dataConnectionConfiguration.isActiveIpCheck() && (ftpIoSession.getRemoteAddress() instanceof InetSocketAddress) && !byName.equals(((InetSocketAddress) ftpIoSession.getRemoteAddress()).getAddress())) {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT.mismatch", null));
                    return;
                }
                try {
                    ftpIoSession.getDataConnection().initActiveDataConnection(new InetSocketAddress(byName, Integer.parseInt(strSubstring2)));
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "EPRT", null));
                } catch (NumberFormatException e7) {
                    this.LOG.debug("Invalid port: " + strSubstring2, e7);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT.invalid", null));
                }
            } catch (UnknownHostException e8) {
                this.LOG.debug("Unknown host: " + strSubstring, e8);
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT.host", null));
            }
        } catch (Exception e9) {
            this.LOG.debug("Exception parsing host and port: " + argument, e9);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "EPRT", null));
        }
    }
}
