package org.apache.ftpserver.command.impl;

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
public class APPE extends AbstractCommand {
    private final a LOG = b.i(APPE.class);

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x012a: MOVE (r8 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:299), block:B:54:0x012a */
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpFile file;
        long j7;
        OutputStream outputStream;
        OutputStream outputStream2;
        try {
            ftpIoSession.resetState();
            String argument = ftpRequest.getArgument();
            if (argument == null) {
                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "APPE", null, null));
            } else {
                ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
                if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                    ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
                } else {
                    OutputStream outputStreamCreateOutputStream = null;
                    try {
                        file = ftpIoSession.getFileSystemView().getFile(argument);
                    } catch (Exception e7) {
                        this.LOG.debug("File system threw exception", e7);
                        file = null;
                    }
                    if (file == null) {
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "APPE.invalid", argument, null));
                    } else {
                        String absolutePath = file.getAbsolutePath();
                        if (file.doesExist() && !file.isFile()) {
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "APPE.invalid", absolutePath, file));
                        } else if (file.isWritable()) {
                            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "APPE", absolutePath));
                            try {
                                DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                                boolean z6 = true;
                                long jTransferFromClient = 0;
                                try {
                                    try {
                                        try {
                                            outputStreamCreateOutputStream = file.createOutputStream(file.doesExist() ? file.getSize() : 0L);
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
                                        j7 = jTransferFromClient;
                                        outputStream = outputStreamCreateOutputStream;
                                        this.LOG.debug("IOException during file upload", e8);
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "APPE", absolutePath, file));
                                        IoUtils.close(outputStream);
                                    }
                                } catch (SocketException e9) {
                                    j7 = jTransferFromClient;
                                    outputStream = outputStreamCreateOutputStream;
                                    this.LOG.debug("SocketException during file upload", e9);
                                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "APPE", absolutePath, file));
                                    IoUtils.close(outputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    IoUtils.close(outputStreamCreateOutputStream);
                                    throw th;
                                }
                                if (!z6) {
                                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "APPE", absolutePath, file, j7));
                                }
                                ftpIoSession.getDataConnection().closeDataConnection();
                                return;
                            } catch (Exception e10) {
                                this.LOG.debug("Exception when getting data input stream", e10);
                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "APPE", absolutePath, file));
                            }
                        } else {
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "APPE.permission", absolutePath, file));
                        }
                    }
                }
            }
            ftpIoSession.getDataConnection().closeDataConnection();
        } catch (Throwable th3) {
            ftpIoSession.getDataConnection().closeDataConnection();
            throw th3;
        }
    }
}
