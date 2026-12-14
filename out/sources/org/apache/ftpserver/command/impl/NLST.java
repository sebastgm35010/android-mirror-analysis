package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.net.SocketException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.command.impl.listing.DirectoryLister;
import org.apache.ftpserver.command.impl.listing.LISTFileFormater;
import org.apache.ftpserver.command.impl.listing.ListArgument;
import org.apache.ftpserver.command.impl.listing.ListArgumentParser;
import org.apache.ftpserver.command.impl.listing.NLSTFileFormater;
import org.apache.ftpserver.ftplet.DataConnection;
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
public class NLST extends AbstractCommand {
    private final a LOG = b.i(NLST.class);
    private final DirectoryLister directoryLister = new DirectoryLister();
    private static final NLSTFileFormater NLST_FILE_FORMATER = new NLSTFileFormater();
    private static final LISTFileFormater LIST_FILE_FORMATER = new LISTFileFormater();

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        try {
            ftpIoSession.resetState();
            ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
            if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
            } else {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "NLST", null));
                try {
                    DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                    try {
                        ListArgument listArgument = ListArgumentParser.parse(ftpRequest.getArgument());
                        dataConnectionOpenConnection.transferToClient(ftpIoSession.getFtpletSession(), this.directoryLister.listFiles(listArgument, ftpIoSession.getFileSystemView(), listArgument.hasOption('l') ? LIST_FILE_FORMATER : NLST_FILE_FORMATER));
                    } catch (IOException e7) {
                        this.LOG.debug("IOException during data transfer", e7);
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "NLST", null));
                    } catch (IllegalArgumentException e8) {
                        this.LOG.debug("Illegal listing syntax: " + ftpRequest.getArgument(), e8);
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "LIST", null));
                    } catch (SocketException e9) {
                        this.LOG.debug("Socket exception during data transfer", e9);
                        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "NLST", null));
                    }
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "NLST", null));
                    ftpIoSession.getDataConnection().closeDataConnection();
                    return;
                } catch (Exception e10) {
                    this.LOG.debug("Exception getting the output data stream", e10);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "NLST", null));
                }
            }
            ftpIoSession.getDataConnection().closeDataConnection();
        } catch (Throwable th) {
            ftpIoSession.getDataConnection().closeDataConnection();
            throw th;
        }
    }
}
