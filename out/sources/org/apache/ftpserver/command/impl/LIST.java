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
import org.apache.ftpserver.ftplet.DataConnection;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.IODataConnectionFactory;
import org.apache.ftpserver.impl.LocalizedDataTransferFtpReply;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerDataConnectionFactory;

/* JADX INFO: loaded from: classes8.dex */
public class LIST extends AbstractCommand {
    private static final LISTFileFormater LIST_FILE_FORMATER = new LISTFileFormater();
    private final a LOG = b.i(LIST.class);
    private final DirectoryLister directoryLister = new DirectoryLister();

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        try {
            ftpIoSession.resetState();
            ListArgument listArgument = ListArgumentParser.parse(ftpRequest.getArgument());
            FtpFile file = ftpIoSession.getFileSystemView().getFile(listArgument.getFile());
            if (file.doesExist()) {
                ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
                if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                    ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
                } else {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "LIST", null));
                    try {
                        DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                        String strListFiles = this.directoryLister.listFiles(listArgument, ftpIoSession.getFileSystemView(), LIST_FILE_FORMATER);
                        try {
                            try {
                                dataConnectionOpenConnection.transferToClient(ftpIoSession.getFtpletSession(), strListFiles);
                            } catch (IllegalArgumentException e7) {
                                this.LOG.debug("Illegal list syntax: " + ftpRequest.getArgument(), e7);
                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "LIST", null, file));
                            }
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "LIST", null, file, strListFiles.length()));
                        } catch (SocketException e8) {
                            this.LOG.debug("Socket exception during list transfer", e8);
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "LIST", null, file));
                        } catch (IOException e9) {
                            this.LOG.debug("IOException during list transfer", e9);
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "LIST", null, file));
                        }
                        ftpIoSession.getDataConnection().closeDataConnection();
                        return;
                    } catch (Exception e10) {
                        this.LOG.debug("Exception getting the output data stream", e10);
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "LIST", null, file));
                    }
                }
            } else {
                this.LOG.debug("Listing on a non-existing file");
                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_450_REQUESTED_FILE_ACTION_NOT_TAKEN, "LIST", null, file));
            }
            ftpIoSession.getDataConnection().closeDataConnection();
        } catch (Throwable th) {
            ftpIoSession.getDataConnection().closeDataConnection();
            throw th;
        }
    }
}
