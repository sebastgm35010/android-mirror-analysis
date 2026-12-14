package org.apache.ftpserver.impl;

import i6.a;
import i6.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.apache.ftpserver.ftplet.DataConnection;
import org.apache.ftpserver.ftplet.DataType;
import org.apache.ftpserver.ftplet.FtpSession;
import org.apache.ftpserver.usermanager.impl.TransferRateRequest;
import org.apache.ftpserver.util.IoUtils;

/* JADX INFO: loaded from: classes8.dex */
public class IODataConnection implements DataConnection {
    private static final byte[] EOL = System.getProperty("line.separator").getBytes();
    private final a LOG = b.i(IODataConnection.class);
    private final ServerDataConnectionFactory factory;
    private final FtpIoSession session;
    private final Socket socket;

    public IODataConnection(Socket socket, FtpIoSession ftpIoSession, ServerDataConnectionFactory serverDataConnectionFactory) {
        this.session = ftpIoSession;
        this.socket = socket;
        this.factory = serverDataConnectionFactory;
    }

    private InputStream getDataInputStream() throws IOException {
        try {
            Socket socket = this.socket;
            if (socket == null) {
                throw new IOException("Cannot open data connection.");
            }
            InputStream inputStream = socket.getInputStream();
            return this.factory.isZipMode() ? new InflaterInputStream(inputStream) : inputStream;
        } catch (IOException e7) {
            this.factory.closeDataConnection();
            throw e7;
        }
    }

    private OutputStream getDataOutputStream() throws IOException {
        try {
            Socket socket = this.socket;
            if (socket == null) {
                throw new IOException("Cannot open data connection.");
            }
            OutputStream outputStream = socket.getOutputStream();
            return this.factory.isZipMode() ? new DeflaterOutputStream(outputStream) : outputStream;
        } catch (IOException e7) {
            this.factory.closeDataConnection();
            throw e7;
        }
    }

    private final long transfer(FtpSession ftpSession, boolean z6, InputStream inputStream, OutputStream outputStream, int i7) throws Throwable {
        boolean z7;
        int i8 = i7;
        boolean z8 = ftpSession.getDataType() == DataType.ASCII;
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = new byte[4096];
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream = IoUtils.getBufferedInputStream(inputStream);
                BufferedOutputStream bufferedOutputStream2 = IoUtils.getBufferedOutputStream(outputStream);
                try {
                    DefaultFtpSession defaultFtpSession = ftpSession instanceof DefaultFtpSession ? (DefaultFtpSession) ftpSession : null;
                    long j7 = 0;
                    long j8 = 0;
                    byte b7 = 0;
                    while (true) {
                        if (i8 > 0) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (jCurrentTimeMillis2 == j7) {
                                jCurrentTimeMillis2 = 1;
                            }
                            if ((1000 * j8) / jCurrentTimeMillis2 > i8) {
                                try {
                                    Thread.sleep(50L);
                                    j7 = 0;
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                        int i9 = bufferedInputStream.read(bArr);
                        if (i9 == -1) {
                            break;
                        }
                        if (defaultFtpSession != null) {
                            if (z6) {
                                defaultFtpSession.increaseWrittenDataBytes(i9);
                            } else {
                                defaultFtpSession.increaseReadDataBytes(i9);
                            }
                        }
                        if (z8) {
                            int i10 = 0;
                            while (i10 < i9) {
                                byte b8 = bArr[i10];
                                boolean z9 = z8;
                                if (z6) {
                                    if (b8 == 10 && b7 != 13) {
                                        bufferedOutputStream2.write(13);
                                    }
                                    bufferedOutputStream2.write(b8);
                                } else if (b8 == 10) {
                                    if (b7 != 13) {
                                        bufferedOutputStream2.write(EOL);
                                    }
                                } else if (b8 == 13) {
                                    bufferedOutputStream2.write(EOL);
                                } else {
                                    bufferedOutputStream2.write(b8);
                                }
                                i10++;
                                b7 = b8;
                                z8 = z9;
                            }
                            z7 = z8;
                        } else {
                            z7 = z8;
                            bufferedOutputStream2.write(bArr, 0, i9);
                        }
                        j8 += (long) i9;
                        notifyObserver();
                        i8 = i7;
                        z8 = z7;
                        j7 = 0;
                    }
                    if (bufferedOutputStream2 != null) {
                        bufferedOutputStream2.flush();
                    }
                    return j8;
                } catch (IOException e7) {
                    e = e7;
                    this.LOG.f("Exception during data transfer, closing data connection socket", e);
                    this.factory.closeDataConnection();
                    throw e;
                } catch (RuntimeException e8) {
                    e = e8;
                    this.LOG.f("Exception during data transfer, closing data connection socket", e);
                    this.factory.closeDataConnection();
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.flush();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e9) {
            e = e9;
        } catch (RuntimeException e10) {
            e = e10;
        }
    }

    protected void notifyObserver() {
        this.session.updateLastAccessTime();
    }

    @Override // org.apache.ftpserver.ftplet.DataConnection
    public final long transferFromClient(FtpSession ftpSession, OutputStream outputStream) throws IOException {
        TransferRateRequest transferRateRequest = (TransferRateRequest) ftpSession.getUser().authorize(new TransferRateRequest());
        int maxUploadRate = transferRateRequest != null ? transferRateRequest.getMaxUploadRate() : 0;
        InputStream dataInputStream = getDataInputStream();
        try {
            return transfer(ftpSession, false, dataInputStream, outputStream, maxUploadRate);
        } finally {
            IoUtils.close(dataInputStream);
        }
    }

    @Override // org.apache.ftpserver.ftplet.DataConnection
    public final long transferToClient(FtpSession ftpSession, InputStream inputStream) throws IOException {
        TransferRateRequest transferRateRequest = (TransferRateRequest) ftpSession.getUser().authorize(new TransferRateRequest());
        int maxDownloadRate = transferRateRequest != null ? transferRateRequest.getMaxDownloadRate() : 0;
        OutputStream dataOutputStream = getDataOutputStream();
        try {
            return transfer(ftpSession, true, inputStream, dataOutputStream, maxDownloadRate);
        } finally {
            IoUtils.close(dataOutputStream);
        }
    }

    @Override // org.apache.ftpserver.ftplet.DataConnection
    public final void transferToClient(FtpSession ftpSession, String str) throws Throwable {
        OutputStreamWriter outputStreamWriter = null;
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(getDataOutputStream(), "UTF-8");
            try {
                outputStreamWriter2.write(str);
                if (ftpSession instanceof DefaultFtpSession) {
                    ((DefaultFtpSession) ftpSession).increaseWrittenDataBytes(str.getBytes("UTF-8").length);
                }
                outputStreamWriter2.flush();
                IoUtils.close(outputStreamWriter2);
            } catch (Throwable th) {
                th = th;
                outputStreamWriter = outputStreamWriter2;
                if (outputStreamWriter != null) {
                    outputStreamWriter.flush();
                }
                IoUtils.close(outputStreamWriter);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
