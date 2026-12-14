package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.net.SocketException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.command.impl.listing.DirectoryLister;
import org.apache.ftpserver.command.impl.listing.ListArgumentParser;
import org.apache.ftpserver.command.impl.listing.MLSTFileFormater;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.IODataConnectionFactory;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerDataConnectionFactory;

/* JADX INFO: loaded from: classes8.dex */
public class MLSD extends AbstractCommand {
    private final a LOG = b.i(MLSD.class);
    private final DirectoryLister directoryLister = new DirectoryLister();

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        try {
            ftpIoSession.resetState();
            ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
            if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
            } else {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "MLSD", null));
                try {
                    try {
                        try {
                            ftpIoSession.getDataConnection().openConnection().transferToClient(ftpIoSession.getFtpletSession(), this.directoryLister.listFiles(ListArgumentParser.parse(ftpRequest.getArgument()), ftpIoSession.getFileSystemView(), new MLSTFileFormater((String[]) ftpIoSession.getAttribute("MLST.types"))));
                        } catch (IllegalArgumentException e7) {
                            this.LOG.debug("Illegal listing syntax: " + ftpRequest.getArgument(), e7);
                            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MLSD", null));
                        }
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "MLSD", null));
                    } catch (SocketException e8) {
                        this.LOG.debug("Socket exception during data transfer", e8);
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "MLSD", null));
                    } catch (IOException e9) {
                        this.LOG.debug("IOException during data transfer", e9);
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "MLSD", null));
                    }
                } catch (Exception e10) {
                    this.LOG.debug("Exception getting the output data stream", e10);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "MLSD", null));
                }
            }
        } finally {
            ftpIoSession.getDataConnection().closeDataConnection();
        }
    }
}
