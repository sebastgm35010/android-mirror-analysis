package org.apache.ftpserver.command.impl;

import androidx.work.WorkRequest;
import i6.a;
import i6.b;
import java.net.InetSocketAddress;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.User;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.impl.ServerFtpStatistics;
import org.apache.ftpserver.usermanager.impl.ConcurrentLoginRequest;
import org.apache.mina.filter.logging.MdcInjectionFilter;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class USER extends AbstractCommand {
    private final a LOG = b.i(USER.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws Throwable {
        boolean z6;
        ServerFtpStatistics serverFtpStatistics = (ServerFtpStatistics) ftpServerContext.getFtpStatistics();
        try {
            ftpIoSession.resetState();
            String argument = ftpRequest.getArgument();
            if (argument == null) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, HttpProxyConstants.USER_PROPERTY, null));
                this.LOG.debug("User failed to login, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            }
            MdcInjectionFilter.setProperty(ftpIoSession, "userName", argument);
            User user = ftpIoSession.getUser();
            if (ftpIoSession.isLoggedIn()) {
                if (argument.equals(user.getName())) {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_230_USER_LOGGED_IN, HttpProxyConstants.USER_PROPERTY, null));
                    return;
                }
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_530_NOT_LOGGED_IN, "USER.invalid", null));
                this.LOG.debug("User failed to login, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            }
            boolean zEquals = argument.equals("anonymous");
            if (zEquals && !ftpServerContext.getConnectionConfig().isAnonymousLoginEnabled()) {
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_530_NOT_LOGGED_IN, "USER.anonymous", null));
                this.LOG.debug("User failed to login, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            }
            int currentAnonymousLoginNumber = serverFtpStatistics.getCurrentAnonymousLoginNumber();
            int maxAnonymousLogins = ftpServerContext.getConnectionConfig().getMaxAnonymousLogins();
            if (maxAnonymousLogins == 0) {
                this.LOG.l("Currently {} anonymous users logged in, unlimited allowed", Integer.valueOf(currentAnonymousLoginNumber));
            } else {
                this.LOG.a("Currently {} out of {} anonymous users logged in", Integer.valueOf(currentAnonymousLoginNumber), Integer.valueOf(maxAnonymousLogins));
            }
            if (zEquals && currentAnonymousLoginNumber >= maxAnonymousLogins) {
                this.LOG.debug("Too many anonymous users logged in, user will be disconnected");
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 421, "USER.anonymous", null));
                this.LOG.debug("User failed to login, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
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
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 421, "USER.login", null));
                this.LOG.debug("User failed to login, session will be closed");
                ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            }
            User userByName = ftpServerContext.getUserManager().getUserByName(argument);
            z6 = true;
            if (userByName != null) {
                if (userByName.authorize(new ConcurrentLoginRequest(serverFtpStatistics.getCurrentUserLoginNumber(userByName) + 1, serverFtpStatistics.getCurrentUserLoginNumber(userByName, ftpIoSession.getRemoteAddress() instanceof InetSocketAddress ? ((InetSocketAddress) ftpIoSession.getRemoteAddress()).getAddress() : null) + 1)) == null) {
                    this.LOG.debug("User logged in too many sessions, user will be disconnected");
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 421, "USER.login", null));
                    this.LOG.debug("User failed to login, session will be closed");
                    ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                    return;
                }
            }
            try {
                ftpIoSession.setUserArgument(argument);
                if (zEquals) {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_331_USER_NAME_OKAY_NEED_PASSWORD, "USER.anonymous", argument));
                } else {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_331_USER_NAME_OKAY_NEED_PASSWORD, HttpProxyConstants.USER_PROPERTY, argument));
                }
            } catch (Throwable th) {
                th = th;
                if (!z6) {
                    this.LOG.debug("User failed to login, session will be closed");
                    ftpIoSession.close(false).awaitUninterruptibly(WorkRequest.MIN_BACKOFF_MILLIS);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z6 = false;
        }
    }
}
