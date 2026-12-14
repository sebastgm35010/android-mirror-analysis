package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.io.OutputStream;
import java.net.SocketException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.DataConnection;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.IODataConnectionFactory;
import org.apache.ftpserver.impl.LocalizedDataTransferFtpReply;
import org.apache.ftpserver.impl.ServerDataConnectionFactory;
import org.apache.ftpserver.impl.ServerFtpStatistics;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class STOU extends AbstractCommand {
    private final a LOG = b.i(STOU.class);

    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x0028, TryCatch #6 {all -> 0x0028, blocks: (B:3:0x0004, B:5:0x000c, B:7:0x0014, B:12:0x002b, B:21:0x005a, B:23:0x0064, B:30:0x0077, B:31:0x008b, B:33:0x0095, B:34:0x00aa, B:35:0x00c5, B:49:0x00ff, B:59:0x0143, B:62:0x015f, B:63:0x0162, B:52:0x011f, B:65:0x0164, B:28:0x006d, B:18:0x003b, B:20:0x0049), top: B:75:0x0004, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008b A[Catch: all -> 0x0028, TryCatch #6 {all -> 0x0028, blocks: (B:3:0x0004, B:5:0x000c, B:7:0x0014, B:12:0x002b, B:21:0x005a, B:23:0x0064, B:30:0x0077, B:31:0x008b, B:33:0x0095, B:34:0x00aa, B:35:0x00c5, B:49:0x00ff, B:59:0x0143, B:62:0x015f, B:63:0x0162, B:52:0x011f, B:65:0x0164, B:28:0x006d, B:18:0x003b, B:20:0x0049), top: B:75:0x0004, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[Catch: all -> 0x0028, TryCatch #6 {all -> 0x0028, blocks: (B:3:0x0004, B:5:0x000c, B:7:0x0014, B:12:0x002b, B:21:0x005a, B:23:0x0064, B:30:0x0077, B:31:0x008b, B:33:0x0095, B:34:0x00aa, B:35:0x00c5, B:49:0x00ff, B:59:0x0143, B:62:0x015f, B:63:0x0162, B:52:0x011f, B:65:0x0164, B:28:0x006d, B:18:0x003b, B:20:0x0049), top: B:75:0x0004, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #6 {all -> 0x0028, blocks: (B:3:0x0004, B:5:0x000c, B:7:0x0014, B:12:0x002b, B:21:0x005a, B:23:0x0064, B:30:0x0077, B:31:0x008b, B:33:0x0095, B:34:0x00aa, B:35:0x00c5, B:49:0x00ff, B:59:0x0143, B:62:0x015f, B:63:0x0162, B:52:0x011f, B:65:0x0164, B:28:0x006d, B:18:0x003b, B:20:0x0049), top: B:75:0x0004, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00de A[Catch: all -> 0x00e2, IOException -> 0x00e5, SocketException -> 0x00e9, TryCatch #3 {IOException -> 0x00e5, blocks: (B:37:0x00d0, B:39:0x00de, B:46:0x00ed, B:48:0x00fc), top: B:69:0x00d0, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc A[Catch: all -> 0x00e2, IOException -> 0x00e5, SocketException -> 0x00e9, TRY_LEAVE, TryCatch #3 {IOException -> 0x00e5, blocks: (B:37:0x00d0, B:39:0x00de, B:46:0x00ed, B:48:0x00fc), top: B:69:0x00d0, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0143 A[Catch: all -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0028, blocks: (B:3:0x0004, B:5:0x000c, B:7:0x0014, B:12:0x002b, B:21:0x005a, B:23:0x0064, B:30:0x0077, B:31:0x008b, B:33:0x0095, B:34:0x00aa, B:35:0x00c5, B:49:0x00ff, B:59:0x0143, B:62:0x015f, B:63:0x0162, B:52:0x011f, B:65:0x0164, B:28:0x006d, B:18:0x003b, B:20:0x0049), top: B:75:0x0004, inners: #7 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00aa, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0124: MOVE (r2 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:293), block:B:55:0x0124 */
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpFile file;
        FtpFile ftpFile;
        String absolutePath;
        boolean z6;
        long jTransferFromClient;
        OutputStream outputStream;
        long j7;
        OutputStream outputStream2;
        ServerFtpStatistics serverFtpStatistics;
        try {
            ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
            if ((dataConnection instanceof IODataConnectionFactory) && ((IODataConnectionFactory) dataConnection).getInetAddress() == null) {
                ftpIoSession.write(new DefaultFtpReply(503, "PORT or PASV must be issued first"));
            } else {
                ftpIoSession.resetState();
                String argument = ftpRequest.getArgument();
                OutputStream outputStreamCreateOutputStream = null;
                if (argument == null) {
                    argument = "ftp.dat";
                } else {
                    try {
                        if (ftpIoSession.getFileSystemView().getFile(argument).isDirectory()) {
                            argument = argument + "/ftp.dat";
                        }
                    } catch (Exception e7) {
                        e = e7;
                        file = null;
                        this.LOG.debug("Exception getting file object", e);
                        ftpFile = file;
                        if (ftpFile == null) {
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOU", null, null));
                        } else {
                            absolutePath = ftpFile.getAbsolutePath();
                            if (!ftpFile.isWritable()) {
                                ftpIoSession.write(new DefaultFtpReply(150, "FILE: " + absolutePath));
                                try {
                                    DataConnection dataConnectionOpenConnection = ftpIoSession.getDataConnection().openConnection();
                                    z6 = true;
                                    jTransferFromClient = 0;
                                    try {
                                        try {
                                            try {
                                                outputStreamCreateOutputStream = ftpFile.createOutputStream(0L);
                                                jTransferFromClient = dataConnectionOpenConnection.transferFromClient(ftpIoSession.getFtpletSession(), outputStreamCreateOutputStream);
                                                if (outputStreamCreateOutputStream != null) {
                                                    outputStreamCreateOutputStream.close();
                                                }
                                                this.LOG.i("File uploaded {}", absolutePath);
                                                serverFtpStatistics = (ServerFtpStatistics) ftpServerContext.getFtpStatistics();
                                                if (serverFtpStatistics != null) {
                                                    serverFtpStatistics.setUpload(ftpIoSession, ftpFile, jTransferFromClient);
                                                }
                                                IoUtils.close(outputStreamCreateOutputStream);
                                                z6 = false;
                                                j7 = jTransferFromClient;
                                            } catch (IOException e8) {
                                                outputStream = outputStreamCreateOutputStream;
                                                j7 = jTransferFromClient;
                                                this.LOG.debug("IOException during data transfer", e8);
                                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_551_REQUESTED_ACTION_ABORTED_PAGE_TYPE_UNKNOWN, "STOU", absolutePath, ftpFile));
                                                IoUtils.close(outputStream);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            outputStreamCreateOutputStream = outputStream2;
                                            IoUtils.close(outputStreamCreateOutputStream);
                                            throw th;
                                        }
                                    } catch (SocketException e9) {
                                        outputStream = outputStreamCreateOutputStream;
                                        j7 = jTransferFromClient;
                                        this.LOG.debug("Socket exception during data transfer", e9);
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_426_CONNECTION_CLOSED_TRANSFER_ABORTED, "STOU", absolutePath, ftpFile));
                                        IoUtils.close(outputStream);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        IoUtils.close(outputStreamCreateOutputStream);
                                        throw th;
                                    }
                                    if (!z6) {
                                        ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "STOU", absolutePath, ftpFile, j7));
                                    }
                                    ftpIoSession.getDataConnection().closeDataConnection();
                                    return;
                                } catch (Exception e10) {
                                    this.LOG.debug("Exception getting the input data stream", e10);
                                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 425, "STOU", absolutePath, ftpFile));
                                }
                            } else {
                                ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOU.permission", absolutePath, ftpFile));
                            }
                        }
                        ftpIoSession.getDataConnection().closeDataConnection();
                    }
                }
                file = ftpIoSession.getFileSystemView().getFile(argument);
                if (file != null) {
                    try {
                        file = getUniqueFile(ftpIoSession, file);
                    } catch (Exception e11) {
                        e = e11;
                        this.LOG.debug("Exception getting file object", e);
                    }
                }
                ftpFile = file;
                if (ftpFile == null) {
                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOU", null, null));
                } else {
                    absolutePath = ftpFile.getAbsolutePath();
                    if (!ftpFile.isWritable()) {
                        ftpIoSession.write(new DefaultFtpReply(150, "FILE: " + absolutePath));
                        DataConnection dataConnectionOpenConnection2 = ftpIoSession.getDataConnection().openConnection();
                        z6 = true;
                        jTransferFromClient = 0;
                        outputStreamCreateOutputStream = ftpFile.createOutputStream(0L);
                        jTransferFromClient = dataConnectionOpenConnection2.transferFromClient(ftpIoSession.getFtpletSession(), outputStreamCreateOutputStream);
                        if (outputStreamCreateOutputStream != null) {
                            outputStreamCreateOutputStream.close();
                        }
                        this.LOG.i("File uploaded {}", absolutePath);
                        serverFtpStatistics = (ServerFtpStatistics) ftpServerContext.getFtpStatistics();
                        if (serverFtpStatistics != null) {
                            serverFtpStatistics.setUpload(ftpIoSession, ftpFile, jTransferFromClient);
                        }
                        IoUtils.close(outputStreamCreateOutputStream);
                        z6 = false;
                        j7 = jTransferFromClient;
                        if (!z6) {
                            ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, "STOU", absolutePath, ftpFile, j7));
                        }
                        ftpIoSession.getDataConnection().closeDataConnection();
                        return;
                    }
                    ftpIoSession.write(LocalizedDataTransferFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "STOU.permission", absolutePath, ftpFile));
                }
            }
            ftpIoSession.getDataConnection().closeDataConnection();
        } catch (Throwable th3) {
            ftpIoSession.getDataConnection().closeDataConnection();
            throw th3;
        }
    }

    protected FtpFile getUniqueFile(FtpIoSession ftpIoSession, FtpFile ftpFile) throws FtpException {
        FileSystemView fileSystemView = ftpIoSession.getFileSystemView();
        String absolutePath = ftpFile.getAbsolutePath();
        while (ftpFile.doesExist()) {
            ftpFile = fileSystemView.getFile(absolutePath + '.' + System.currentTimeMillis());
            if (ftpFile == null) {
                break;
            }
        }
        return ftpFile;
    }
}
