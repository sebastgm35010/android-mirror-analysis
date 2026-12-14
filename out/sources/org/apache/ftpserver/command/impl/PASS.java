package org.apache.ftpserver.command.impl;

import androidx.work.WorkRequest;
import i6.a;
import i6.b;
import java.net.InetSocketAddress;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.AuthenticationFailedException;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.User;
import org.apache.ftpserver.ftplet.UserManager;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerFtpStatistics;
import org.apache.ftpserver.usermanager.AnonymousAuthentication;
import org.apache.ftpserver.usermanager.UsernamePasswordAuthentication;
import org.apache.ftpserver.usermanager.impl.UserMetadata;

/* JADX INFO: loaded from: classes8.dex */
public class PASS extends AbstractCommand {
    private final a LOG = b.i(PASS.class);

    private void delayAfterLoginFailure(int i7) {
        if (i7 > 0) {
            this.LOG.debug("Waiting for " + i7 + " milliseconds due to login failure");
            try {
                Thread.sleep(i7);
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws Throwable {
        User userAuthenticate;
        boolean z6;
        ServerFtpStatistics serverFtpStatistics = (ServerFtpStatistics) ftpServerContext.getFtpStatistics();
        boolean z7 = false;
        try {
            ftpIoSession.resetState();
            String argument = ftpRequest.getArgument();
            String userArgument = ftpIoSession.getUserArgument();
            if (userArgument == null && ftpIoSession.getUser() == null) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 503, "PASS", null));
                ftpIoSession.reinitialize();
                return;
            }
            if (ftpIoSession.isLoggedIn()) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 202, "PASS", null));
                ftpIoSession.reinitialize();
                return;
            }
            boolean z8 = userArgument != null && userArgument.equals("anonymous");
            if (z8) {
                int currentAnonymousLoginNumber = serverFtpStatistics.getCurrentAnonymousLoginNumber();
                int maxAnonymousLogins = ftpServerContext.getConnectionConfig().getMaxAnonymousLogins();
                if (maxAnonymousLogins == 0) {
                    this.LOG.l("Currently {} anonymous users logged in, unlimited allowed", Integer.valueOf(currentAnonymousLoginNumber));
                } else {
                    this.LOG.a("Currently {} out of {} anonymous users logged in", Integer.valueOf(currentAnonymousLoginNumber), Integer.valueOf(maxAnonymousLogins));
                }
                if (currentAnonymousLoginNumber >= maxAnonymousLogins) {
                    this.LOG.debug("Too many anonymous users logged in, user will be disconnected");
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 421, "PASS.anonymous", null));
                    ftpIoSession.reinitialize();
                    return;
                }
            }
            int currentLoginNumber = serverFtpStatistics.getCurrentLoginNumber();
            int maxLogins = ftpServerContext.getConnectionConfig().getMaxLogins();
            if (maxLogins == 0) {
                this.LOG.l("Currently {} users logged in, unlimited allowed", Integer.valueOf(currentLoginNumber));
            } else {
                this.LOG.a("Currently {} out of {} users logged in", Integer.valueOf(currentLoginNumber), Integer.valueOf(maxLogins));
            }
            if (maxLogins != 0 && currentLoginNumber >= maxLogins) {
                this.LOG.debug("Too many users logged in, user will be disconnected");
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 421, "PASS.login", null));
                ftpIoSession.reinitialize();
                return;
            }
            UserManager userManager = ftpServerContext.getUserManager();
            try {
                UserMetadata userMetadata = new UserMetadata();
                if (ftpIoSession.getRemoteAddress() instanceof InetSocketAddress) {
                    userMetadata.setInetAddress(((InetSocketAddress) ftpIoSession.getRemoteAddress()).getAddress());
                }
                userMetadata.setCertificateChain(ftpIoSession.getClientCertificates());
                userAuthenticate = userManager.authenticate(z8 ? new AnonymousAuthentication(userMetadata) : new UsernamePasswordAuthentication(userArgument, argument, userMetadata));
            } catch (AuthenticationFailedException unused) {
                this.LOG.w("User failed to log in");
                userAuthenticate = null;
            } catch (Exception e7) {
                this.LOG.f("PASS.execute()", e7);
                userAuthenticate = null;
            }
            User user = ftpIoSession.getUser();
            String userArgument2 = ftpIoSession.getUserArgument();
            int maxIdleTime = ftpIoSession.getMaxIdleTime();
            if (userAuthenticate == null) {
                ftpIoSession.setUser(null);
                z6 = false;
            } else if (!userAuthenticate.getEnabled()) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_530_NOT_LOGGED_IN, "PASS", null));
                ftpIoSession.reinitialize();
                return;
            } else {
                ftpIoSession.setUser(userAuthenticate);
                ftpIoSession.setUserArgument(null);
                ftpIoSession.setMaxIdleTime(userAuthenticate.getMaxIdleTime());
                z6 = true;
            }
            try {
                if (z6) {
                    ftpIoSession.setLogin(ftpServerContext.getFileSystemManager().createFileSystemView(userAuthenticate));
                    serverFtpStatistics.setLogin(ftpIoSession);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_230_USER_LOGGED_IN, "PASS", userArgument));
                    if (z8) {
                        this.LOG.n("Anonymous login success - " + argument);
                    } else {
                        this.LOG.n("Login success - " + userArgument);
                    }
                    if (z6) {
                        return;
                    }
                    ftpIoSession.reinitialize();
                    return;
                }
                ftpIoSession.setUser(user);
                ftpIoSession.setUserArgument(userArgument2);
                ftpIoSession.setMaxIdleTime(maxIdleTime);
                delayAfterLoginFailure(ftpServerContext.getConnectionConfig().getLoginFailureDelay());
                this.LOG.w("Login failure - " + userArgument);
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_530_NOT_LOGGED_IN, "PASS", userArgument));
                serverFtpStatistics.setLoginFail(ftpIoSession);
                ftpIoSession.increaseFailedLogins();
                int maxLoginFailures = ftpServerContext.getConnectionConfig().getMaxLoginFailures();
                if (maxLoginFailures != 0 && ftpIoSession.getFailedLogins() >= maxLoginFailures) {
                    this.LOG.w("User exceeded the number of allowed failed logins, session will be closed");
                    ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                }
                if (z6) {
                    return;
                }
                ftpIoSession.reinitialize();
                return;
            } catch (Throwable th) {
                th = th;
                z7 = z6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (!z7) {
            ftpIoSession.reinitialize();
        }
        throw th;
    }
}
