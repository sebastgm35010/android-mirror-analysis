package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import org.apache.ftpserver.DataConnectionException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerDataConnectionFactory;
import org.apache.ftpserver.util.SocketAddressEncoder;

/* JADX INFO: loaded from: classes8.dex */
public class PASV extends AbstractCommand {
    private final a LOG = b.i(PASV.class);

    private InetAddress resolveAddress(String str) throws DataConnectionException {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e7) {
            throw new DataConnectionException(e7.getLocalizedMessage(), e7);
        }
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
        String passiveExternalAddress = getPassiveExternalAddress(ftpIoSession);
        try {
            InetSocketAddress inetSocketAddressInitPassiveDataConnection = dataConnection.initPassiveDataConnection();
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_227_ENTERING_PASSIVE_MODE, "PASV", SocketAddressEncoder.encode(new InetSocketAddress(passiveExternalAddress != null ? resolveAddress(passiveExternalAddress) : inetSocketAddressInitPassiveDataConnection.getAddress(), inetSocketAddressInitPassiveDataConnection.getPort()))));
        } catch (DataConnectionException e7) {
            this.LOG.f("Failed to open passive data connection", e7);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "PASV", null));
        }
    }

    protected String getPassiveExternalAddress(FtpIoSession ftpIoSession) {
        return ftpIoSession.getListener().getDataConnectionConfiguration().getPassiveExernalAddress();
    }
}
