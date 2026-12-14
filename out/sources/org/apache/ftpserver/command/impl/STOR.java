package org.apache.ftpserver.command.impl;

import androidx.work.WorkRequest;
import i6.a;
import i6.b;
import java.io.IOException;
import java.io.OutputStream;
import java.net.SocketException;
import org.apache.ftpserver.command.AbstractCommand;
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
import org.apache.ftpserver.impl.ServerFtpStatistics;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class STOR extends AbstractCommand {
    private final a LOG = b.i(STOR.class);

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0108: MOVE (r10 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:265), block:B:45:0x0108 */
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpFile file;
        OutputStream outputStream;
        long j7;
        OutputStream outputStream2;
        try {
            long fileOffset = ftpIoSession.getFileOffset();
            String argument = ftpRequest.getArgument();
            if (argument == null) {
                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "STOR", null, null));
            } else {
                ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
                if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                    ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
                } else {
                    OutputStream outputStreamCreateOutputStream = null;
                    try {
                        file = ftpIoSession.getFileSystemView().getFile(argument);
                    } catch (Exception e7) {
                        this.LOG.debug("Exception getting file object", e7);
                        file = null;
                    }
                    if (file == null) {
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOR.invalid", argument, file));
                    } else {
                        String absolutePath = file.getAbsolutePath();
                        if (file.isWritable()) {
                            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "STOR", absolutePath)).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                            try {
                                DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                                boolean z6 = true;
                                long jTransferFromClient = 0;
                                try {
                                    try {
                                        try {
                                            outputStreamCreateOutputStream = file.createOutputStream(fileOffset);
                                            jTransferFromClient = dataConnectionOpenConnection.transferFromClient(ftpIoSession.getFtpletSession(), outputStreamCreateOutputStream);
                                            if (outputStreamCreateOutputStream != null) {
                                                outputStreamCreateOutputStream.close();
                                            }
                                            this.LOG.i("File uploaded {}", absolutePath);
                                            ((ServerFtpStatistics) ftpServerContext.getFtpStatistics()).setUpload(ftpIoSession, file, jTransferFromClient);
                                            IoUtils.close(outputStreamCreateOutputStream);
                                            z6 = false;
                                            j7 = jTransferFromClient;
                                        } catch (Throwable th) {
                                            th = th;
                                            outputStreamCreateOutputStream = outputStream2;
                                            IoUtils.close(outputStreamCreateOutputStream);
                                            throw th;
                                        }
                                    } catch (IOException e8) {
                                        outputStream = outputStreamCreateOutputStream;
                                        j7 = jTransferFromClient;
                                        this.LOG.debug("IOException during data transfer", e8);
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "STOR", absolutePath, file));
                                        IoUtils.close(outputStream);
                                    }
                                } catch (SocketException e9) {
                                    outputStream = outputStreamCreateOutputStream;
                                    j7 = jTransferFromClient;
                                    this.LOG.debug("Socket exception during data transfer", e9);
                                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "STOR", absolutePath, file));
                                    IoUtils.close(outputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    IoUtils.close(outputStreamCreateOutputStream);
                                    throw th;
                                }
                                if (!z6) {
                                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "STOR", absolutePath, file, j7));
                                }
                                ftpIoSession.resetState();
                                ftpIoSession.getDataConnection().closeDataConnection();
                                return;
                            } catch (Exception e10) {
                                this.LOG.debug("Exception getting the input data stream", e10);
                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "STOR", absolutePath, file));
                            }
                        } else {
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOR.permission", absolutePath, file));
                        }
                    }
                }
            }
            ftpIoSession.resetState();
            ftpIoSession.getDataConnection().closeDataConnection();
        } catch (Throwable th3) {
            ftpIoSession.resetState();
            ftpIoSession.getDataConnection().closeDataConnection();
            throw th3;
        }
    }
}
