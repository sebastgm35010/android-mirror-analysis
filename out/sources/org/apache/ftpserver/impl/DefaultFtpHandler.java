package org.apache.ftpserver.impl;

import androidx.work.WorkRequest;
import i6.a;
import i6.b;
import java.io.IOException;
import java.nio.charset.MalformedInputException;
import org.apache.ftpserver.command.Command;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.FtpletResult;
import org.apache.ftpserver.ftpletcontainer.FtpletContainer;
import org.apache.ftpserver.listener.Listener;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.write.WriteToClosedSessionException;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultFtpHandler implements FtpHandler {
    private static final String[] NON_AUTHENTICATED_COMMANDS = {HttpProxyConstants.USER_PROPERTY, "PASS", "AUTH", "QUIT", "PROT", "PBSZ"};
    private final a LOG = b.i(DefaultFtpHandler.class);
    private FtpServerContext context;
    private Listener listener;

    private boolean isCommandOkWithoutAuthentication(String str) {
        for (String str2 : NON_AUTHENTICATED_COMMANDS) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void exceptionCaught(FtpIoSession ftpIoSession, Throwable th) throws Exception {
        if ((th instanceof ProtocolDecoderException) && (th.getCause() instanceof MalformedInputException)) {
            this.LOG.j("Client sent command that could not be decoded: {}", ((ProtocolDecoderException) th).getHexdump());
            ftpIoSession.write(new DefaultFtpReply(501, "Invalid character in command"));
        } else if (th instanceof WriteToClosedSessionException) {
            this.LOG.j("Client closed connection before all replies could be sent, last reply was {}", ((WriteToClosedSessionException) th).getRequest());
            ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
        } else {
            this.LOG.error("Exception caught, closing session", th);
            ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void init(FtpServerContext ftpServerContext, Listener listener) {
        this.context = ftpServerContext;
        this.listener = listener;
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void messageReceived(FtpIoSession ftpIoSession, FtpRequest ftpRequest) throws Exception {
        FtpletResult ftpletResultBeforeCommand;
        FtpletResult ftpletResultAfterCommand;
        try {
            ftpIoSession.updateLastAccessTime();
            String command = ftpRequest.getCommand();
            Command command2 = this.context.getCommandFactory().getCommand(command);
            if (!ftpIoSession.isLoggedIn() && !isCommandOkWithoutAuthentication(command)) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, this.context, FtpReply.REPLY_530_NOT_LOGGED_IN, "permission", null));
                return;
            }
            FtpletContainer ftpletContainer = this.context.getFtpletContainer();
            try {
                ftpletResultBeforeCommand = ftpletContainer.beforeCommand(ftpIoSession.getFtpletSession(), ftpRequest);
            } catch (Exception e7) {
                this.LOG.debug("Ftplet container threw exception", e7);
                ftpletResultBeforeCommand = FtpletResult.DISCONNECT;
            }
            if (ftpletResultBeforeCommand == FtpletResult.DISCONNECT) {
                this.LOG.debug("Ftplet returned DISCONNECT, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            }
            if (ftpletResultBeforeCommand != FtpletResult.SKIP) {
                if (command2 != null) {
                    synchronized (ftpIoSession) {
                        command2.execute(ftpIoSession, this.context, ftpRequest);
                    }
                } else {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, this.context, 502, "not.implemented", null));
                }
                try {
                    ftpletResultAfterCommand = ftpletContainer.afterCommand(ftpIoSession.getFtpletSession(), ftpRequest, ftpIoSession.getLastReply());
                } catch (Exception e8) {
                    this.LOG.debug("Ftplet container threw exception", e8);
                    ftpletResultAfterCommand = FtpletResult.DISCONNECT;
                }
                if (ftpletResultAfterCommand == FtpletResult.DISCONNECT) {
                    this.LOG.debug("Ftplet returned DISCONNECT, session will be closed");
                    ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                }
            }
        } catch (Exception e9) {
            try {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, this.context, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, null, null));
            } catch (Exception unused) {
            }
            if (e9 instanceof IOException) {
                throw ((IOException) e9);
            }
            this.LOG.f("RequestHandler.service()", e9);
        }
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void messageSent(FtpIoSession ftpIoSession, FtpReply ftpReply) throws Exception {
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void sessionClosed(FtpIoSession ftpIoSession) throws Exception {
        this.LOG.debug("Closing session");
        try {
            this.context.getFtpletContainer().onDisconnect(ftpIoSession.getFtpletSession());
        } catch (Exception e7) {
            this.LOG.f("Ftplet threw an exception on disconnect", e7);
        }
        try {
            ServerDataConnectionFactory dataConnection = ftpIoSession.getDataConnection();
            if (dataConnection != null) {
                dataConnection.closeDataConnection();
            }
        } catch (Exception e8) {
            this.LOG.f("Data connection threw an exception on disconnect", e8);
        }
        FileSystemView fileSystemView = ftpIoSession.getFileSystemView();
        if (fileSystemView != null) {
            try {
                fileSystemView.dispose();
            } catch (Exception e9) {
                this.LOG.f("FileSystemView threw an exception on disposal", e9);
            }
        }
        ServerFtpStatistics serverFtpStatistics = (ServerFtpStatistics) this.context.getFtpStatistics();
        if (serverFtpStatistics != null) {
            serverFtpStatistics.setLogout(ftpIoSession);
            serverFtpStatistics.setCloseConnection(ftpIoSession);
            this.LOG.debug("Statistics login and connection count decreased due to session close");
        } else {
            this.LOG.w("Statistics not available in session, can not decrease login and connection count");
        }
        this.LOG.debug("Session closed");
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void sessionCreated(FtpIoSession ftpIoSession) throws Exception {
        ftpIoSession.setListener(this.listener);
        ServerFtpStatistics serverFtpStatistics = (ServerFtpStatistics) this.context.getFtpStatistics();
        if (serverFtpStatistics != null) {
            serverFtpStatistics.setOpenConnection(ftpIoSession);
        }
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void sessionIdle(FtpIoSession ftpIoSession, IdleStatus idleStatus) throws Exception {
        this.LOG.n("Session idle, closing");
        ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
    }

    @Override // org.apache.ftpserver.impl.FtpHandler
    public void sessionOpened(FtpIoSession ftpIoSession) throws Exception {
        FtpletResult ftpletResultOnConnect;
        try {
            ftpletResultOnConnect = this.context.getFtpletContainer().onConnect(ftpIoSession.getFtpletSession());
        } catch (Exception e7) {
            this.LOG.debug("Ftplet threw exception", e7);
            ftpletResultOnConnect = FtpletResult.DISCONNECT;
        }
        if (ftpletResultOnConnect == FtpletResult.DISCONNECT) {
            this.LOG.debug("Ftplet returned DISCONNECT, session will be closed");
            ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
        } else {
            ftpIoSession.updateLastAccessTime();
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, null, this.context, FtpReply.REPLY_220_SERVICE_READY, null, null));
        }
    }
}
