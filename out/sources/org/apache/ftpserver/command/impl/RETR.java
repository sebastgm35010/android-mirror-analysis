package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.DataConnection;
import org.apache.ftpserver.ftplet.DataType;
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
public class RETR extends AbstractCommand {
    private final a LOG = b.i(RETR.class);

    /* JADX WARN: Not initialized variable reg: 17, insn: 0x013e: MOVE (r10 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:319), block:B:52:0x013e */
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpFile file;
        long j7;
        InputStream inputStream;
        long j8;
        InputStream inputStream2;
        try {
            long fileOffset = ftpIoSession.getFileOffset();
            String argument = ftpRequest.getArgument();
            if (argument == null) {
                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "RETR", null, null));
            } else {
                InputStream inputStreamOpenInputStream = null;
                try {
                    file = ftpIoSession.getFileSystemView().getFile(argument);
                } catch (Exception e7) {
                    this.LOG.debug("Exception getting file object", e7);
                    file = null;
                }
                if (file == null) {
                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "RETR.missing", argument, file));
                } else {
                    String absolutePath = file.getAbsolutePath();
                    if (!file.doesExist()) {
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "RETR.missing", absolutePath, file));
                    } else if (!file.isFile()) {
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "RETR.invalid", absolutePath, file));
                    } else if (file.isReadable()) {
                        ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
                        if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                            ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
                        } else {
                            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 150, "RETR", null));
                            try {
                                DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                                boolean z6 = true;
                                long jTransferToClient = 0;
                                try {
                                    try {
                                        try {
                                            inputStreamOpenInputStream = openInputStream(ftpIoSession, file, fileOffset);
                                            jTransferToClient = dataConnectionOpenConnection.transferToClient(ftpIoSession.getFtpletSession(), inputStreamOpenInputStream);
                                            if (inputStreamOpenInputStream != null) {
                                                inputStreamOpenInputStream.close();
                                            }
                                            this.LOG.i("File downloaded {}", absolutePath);
                                            ServerFtpStatistics serverFtpStatistics = (ServerFtpStatistics) ftpServerContext.getFtpStatistics();
                                            if (serverFtpStatistics != null) {
                                                serverFtpStatistics.setDownload(ftpIoSession, file, jTransferToClient);
                                            }
                                            IoUtils.close(inputStreamOpenInputStream);
                                            z6 = false;
                                            j8 = jTransferToClient;
                                        } catch (IOException e8) {
                                            j7 = jTransferToClient;
                                            inputStream = inputStreamOpenInputStream;
                                            this.LOG.debug("IOException during data transfer", e8);
                                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "RETR", absolutePath, file, j7));
                                            IoUtils.close(inputStream);
                                            j8 = j7;
                                        }
                                    } catch (SocketException e9) {
                                        j7 = jTransferToClient;
                                        inputStream = inputStreamOpenInputStream;
                                        this.LOG.debug("Socket exception during data transfer", e9);
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "RETR", absolutePath, file, j7));
                                        IoUtils.close(inputStream);
                                        j8 = j7;
                                    } catch (Throwable th) {
                                        th = th;
                                        IoUtils.close(inputStreamOpenInputStream);
                                        throw th;
                                    }
                                    if (!z6) {
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "RETR", absolutePath, file, j8));
                                    }
                                    ftpIoSession.resetState();
                                    ftpIoSession.getDataConnection().closeDataConnection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStreamOpenInputStream = inputStream2;
                                    IoUtils.close(inputStreamOpenInputStream);
                                    throw th;
                                }
                            } catch (Exception e10) {
                                this.LOG.debug("Exception getting the output data stream", e10);
                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "RETR", null, file));
                            }
                        }
                    } else {
                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "RETR.permission", absolutePath, file));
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

    public InputStream openInputStream(FtpIoSession ftpIoSession, FtpFile ftpFile, long j7) throws IOException {
        if (ftpIoSession.getDataType() != DataType.ASCII) {
            return ftpFile.createInputStream(j7);
        }
        long j8 = 0;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(ftpFile.createInputStream(0L));
        while (true) {
            long j9 = 1 + j8;
            if (j8 >= j7) {
                return bufferedInputStream;
            }
            int i7 = bufferedInputStream.read();
            if (i7 == -1) {
                throw new IOException("Cannot skip");
            }
            j8 = i7 == 10 ? j8 + 2 : j9;
        }
    }
}
