package org.apache.ftpserver.impl;

import i6.a;
import i6.b;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.apache.ftpserver.DataConnectionConfiguration;
import org.apache.ftpserver.DataConnectionException;
import org.apache.ftpserver.ftplet.DataConnection;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ssl.ClientAuth;
import org.apache.ftpserver.ssl.SslConfiguration;

/* JADX INFO: loaded from: classes8.dex */
public class IODataConnectionFactory implements ServerDataConnectionFactory {
    InetAddress address;
    private Socket dataSoc;
    boolean secure;
    ServerSocket servSoc;
    private FtpServerContext serverContext;
    InetAddress serverControlAddress;
    FtpIoSession session;
    private final a LOG = b.i(IODataConnectionFactory.class);
    int port = 0;
    long requestTime = 0;
    boolean passive = false;
    private boolean isZip = false;

    public IODataConnectionFactory(FtpServerContext ftpServerContext, FtpIoSession ftpIoSession) {
        this.secure = false;
        this.session = ftpIoSession;
        this.serverContext = ftpServerContext;
        if (ftpIoSession == null || ftpIoSession.getListener() == null || !ftpIoSession.getListener().getDataConnectionConfiguration().isImplicitSsl()) {
            return;
        }
        this.secure = true;
    }

    private synchronized Socket createDataSocket() throws Exception {
        try {
            this.dataSoc = null;
            DataConnectionConfiguration dataConnectionConfiguration = this.session.getListener().getDataConnectionConfiguration();
            try {
                if (this.passive) {
                    if (this.secure) {
                        this.LOG.debug("Opening secure passive data connection");
                        SslConfiguration sslConfiguration = getSslConfiguration();
                        if (sslConfiguration == null) {
                            throw new FtpException("Data connection SSL not configured");
                        }
                        SSLSocketFactory socketFactory = sslConfiguration.getSocketFactory();
                        Socket socketAccept = this.servSoc.accept();
                        SSLSocket sSLSocket = (SSLSocket) socketFactory.createSocket(socketAccept, socketAccept.getInetAddress().getHostAddress(), socketAccept.getPort(), true);
                        sSLSocket.setUseClientMode(false);
                        if (sslConfiguration.getClientAuth() == ClientAuth.NEED) {
                            sSLSocket.setNeedClientAuth(true);
                        } else if (sslConfiguration.getClientAuth() == ClientAuth.WANT) {
                            sSLSocket.setWantClientAuth(true);
                        }
                        if (sslConfiguration.getEnabledCipherSuites() != null) {
                            sSLSocket.setEnabledCipherSuites(sslConfiguration.getEnabledCipherSuites());
                        }
                        this.dataSoc = sSLSocket;
                    } else {
                        this.LOG.debug("Opening passive data connection");
                        this.dataSoc = this.servSoc.accept();
                    }
                    if (dataConnectionConfiguration.isPassiveIpCheck()) {
                        InetAddress address = ((InetSocketAddress) this.session.getRemoteAddress()).getAddress();
                        InetAddress inetAddress = this.dataSoc.getInetAddress();
                        if (!inetAddress.equals(address)) {
                            this.LOG.w("Passive IP Check failed. Closing data connection from " + inetAddress + " as it does not match the expected address " + address);
                            closeDataConnection();
                            return null;
                        }
                    }
                    this.dataSoc.setSoTimeout(this.session.getListener().getDataConnectionConfiguration().getIdleTime() * 1000);
                    this.LOG.debug("Passive data connection opened");
                } else {
                    if (this.secure) {
                        this.LOG.debug("Opening secure active data connection");
                        SslConfiguration sslConfiguration2 = getSslConfiguration();
                        if (sslConfiguration2 == null) {
                            throw new FtpException("Data connection SSL not configured");
                        }
                        SSLSocket sSLSocket2 = (SSLSocket) sslConfiguration2.getSocketFactory().createSocket();
                        sSLSocket2.setUseClientMode(false);
                        if (sslConfiguration2.getEnabledCipherSuites() != null) {
                            sSLSocket2.setEnabledCipherSuites(sslConfiguration2.getEnabledCipherSuites());
                        }
                        this.dataSoc = sSLSocket2;
                    } else {
                        this.LOG.debug("Opening active data connection");
                        this.dataSoc = new Socket();
                    }
                    this.dataSoc.setReuseAddress(true);
                    InetAddress inetAddressResolveAddress = resolveAddress(dataConnectionConfiguration.getActiveLocalAddress());
                    if (inetAddressResolveAddress == null) {
                        inetAddressResolveAddress = ((InetSocketAddress) this.session.getLocalAddress()).getAddress();
                    }
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddressResolveAddress, dataConnectionConfiguration.getActiveLocalPort());
                    this.LOG.l("Binding active data connection to {}", inetSocketAddress);
                    this.dataSoc.bind(inetSocketAddress);
                    this.dataSoc.connect(new InetSocketAddress(this.address, this.port));
                }
                this.dataSoc.setSoTimeout(dataConnectionConfiguration.getIdleTime() * 1000);
                Socket socket = this.dataSoc;
                if (socket instanceof SSLSocket) {
                    ((SSLSocket) socket).startHandshake();
                }
                return this.dataSoc;
            } catch (Exception e7) {
                closeDataConnection();
                this.LOG.f("FtpDataConnection.getDataSocket()", e7);
                throw e7;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private SslConfiguration getSslConfiguration() {
        SslConfiguration sslConfiguration = this.session.getListener().getDataConnectionConfiguration().getSslConfiguration();
        return sslConfiguration == null ? this.session.getListener().getSslConfiguration() : sslConfiguration;
    }

    private InetAddress resolveAddress(String str) throws DataConnectionException {
        if (str == null) {
            return null;
        }
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e7) {
            throw new DataConnectionException("Failed to resolve address", e7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // org.apache.ftpserver.ftplet.DataConnectionFactory
    public synchronized void closeDataConnection() {
        ServerSocket serverSocket;
        FtpIoSession ftpIoSession;
        DataConnectionConfiguration dataConnectionConfiguration;
        Socket socket = this.dataSoc;
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception e7) {
                this.LOG.f("FtpDataConnection.closeDataSocket()", e7);
            }
            this.dataSoc = null;
            serverSocket = this.servSoc;
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (Exception e8) {
                    this.LOG.f("FtpDataConnection.closeDataSocket()", e8);
                }
                ftpIoSession = this.session;
                if (ftpIoSession != null && (dataConnectionConfiguration = ftpIoSession.getListener().getDataConnectionConfiguration()) != null) {
                    dataConnectionConfiguration.releasePassivePort(this.port);
                }
                this.servSoc = null;
            }
            this.requestTime = 0L;
        } else {
            serverSocket = this.servSoc;
            if (serverSocket != null) {
                serverSocket.close();
                ftpIoSession = this.session;
                if (ftpIoSession != null) {
                    dataConnectionConfiguration.releasePassivePort(this.port);
                }
                this.servSoc = null;
            }
            this.requestTime = 0L;
        }
        throw th;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public void dispose() {
        closeDataConnection();
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public InetAddress getInetAddress() {
        return this.address;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public int getPort() {
        return this.port;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public synchronized void initActiveDataConnection(InetSocketAddress inetSocketAddress) {
        closeDataConnection();
        this.passive = false;
        this.address = inetSocketAddress.getAddress();
        this.port = inetSocketAddress.getPort();
        this.requestTime = System.currentTimeMillis();
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public synchronized InetSocketAddress initPassiveDataConnection() throws DataConnectionException {
        try {
            this.LOG.debug("Initiating passive data connection");
            closeDataConnection();
            int iRequestPassivePort = this.session.getListener().getDataConnectionConfiguration().requestPassivePort();
            if (iRequestPassivePort == -1) {
                this.servSoc = null;
                throw new DataConnectionException("Cannot find an available passive port.");
            }
            try {
                DataConnectionConfiguration dataConnectionConfiguration = this.session.getListener().getDataConnectionConfiguration();
                if (dataConnectionConfiguration.getPassiveAddress() == null) {
                    this.address = this.serverControlAddress;
                } else {
                    this.address = resolveAddress(dataConnectionConfiguration.getPassiveAddress());
                }
                if (this.secure) {
                    this.LOG.a("Opening SSL passive data connection on address \"{}\" and port {}", this.address, Integer.valueOf(iRequestPassivePort));
                    if (getSslConfiguration() == null) {
                        throw new DataConnectionException("Data connection SSL required but not configured.");
                    }
                    this.servSoc = new ServerSocket(iRequestPassivePort, 0, this.address);
                    this.LOG.a("SSL Passive data connection created on address \"{}\" and port {}", this.address, Integer.valueOf(iRequestPassivePort));
                } else {
                    this.LOG.a("Opening passive data connection on address \"{}\" and port {}", this.address, Integer.valueOf(iRequestPassivePort));
                    this.servSoc = new ServerSocket(iRequestPassivePort, 0, this.address);
                    this.LOG.a("Passive data connection created on address \"{}\" and port {}", this.address, Integer.valueOf(iRequestPassivePort));
                }
                this.port = this.servSoc.getLocalPort();
                this.servSoc.setSoTimeout(dataConnectionConfiguration.getIdleTime() * 1000);
                this.passive = true;
                this.requestTime = System.currentTimeMillis();
            } catch (Exception e7) {
                closeDataConnection();
                throw new DataConnectionException("Failed to initate passive data connection: " + e7.getMessage(), e7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return new InetSocketAddress(this.address, this.port);
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory, org.apache.ftpserver.ftplet.DataConnectionFactory
    public boolean isSecure() {
        return this.secure;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public synchronized boolean isTimeout(long j7) {
        if (this.requestTime == 0) {
            return false;
        }
        if (this.dataSoc != null) {
            return false;
        }
        int idleTime = this.session.getListener().getDataConnectionConfiguration().getIdleTime() * 1000;
        if (idleTime == 0) {
            return false;
        }
        return j7 - this.requestTime >= ((long) idleTime);
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public boolean isZipMode() {
        return this.isZip;
    }

    @Override // org.apache.ftpserver.ftplet.DataConnectionFactory
    public DataConnection openConnection() throws Exception {
        return new IODataConnection(createDataSocket(), this.session, this);
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public void setSecure(boolean z6) {
        this.secure = z6;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public void setServerControlAddress(InetAddress inetAddress) {
        this.serverControlAddress = inetAddress;
    }

    @Override // org.apache.ftpserver.impl.ServerDataConnectionFactory
    public void setZipMode(boolean z6) {
        this.isZip = z6;
    }
}
