package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.DefaultFtpReply;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.User;
import org.apache.ftpserver.ftplet.UserManager;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.usermanager.impl.TransferRateRequest;
import org.apache.ftpserver.usermanager.impl.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class SITE_DESCUSER extends AbstractCommand {
    private final a LOG = b.i(SITE_DESCUSER.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        if (!ftpServerContext.getUserManager().isAdmin(ftpIoSession.getUser().getName())) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_530_NOT_LOGGED_IN, "SITE", null));
            return;
        }
        String argument = ftpRequest.getArgument();
        int iIndexOf = argument.indexOf(32);
        if (iIndexOf == -1) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 503, "SITE.DESCUSER", null));
            return;
        }
        String strSubstring = argument.substring(iIndexOf + 1);
        UserManager userManager = ftpServerContext.getUserManager();
        User userByName = null;
        try {
            if (userManager.doesExist(strSubstring)) {
                userByName = userManager.getUserByName(strSubstring);
            }
        } catch (FtpException e7) {
            this.LOG.debug("Exception trying to get user from user manager", e7);
        }
        if (userByName == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "SITE.DESCUSER", strSubstring));
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("\n");
        sb.append("userid          : ");
        sb.append(userByName.getName());
        sb.append("\n");
        sb.append("userpassword    : ********\n");
        sb.append("homedirectory   : ");
        sb.append(userByName.getHomeDirectory());
        sb.append("\n");
        sb.append("writepermission : ");
        sb.append(userByName.authorize(new WriteRequest()) != null);
        sb.append("\n");
        sb.append("enableflag      : ");
        sb.append(userByName.getEnabled());
        sb.append("\n");
        sb.append("idletime        : ");
        sb.append(userByName.getMaxIdleTime());
        sb.append("\n");
        TransferRateRequest transferRateRequest = (TransferRateRequest) ftpIoSession.getUser().authorize(new TransferRateRequest());
        if (transferRateRequest != null) {
            sb.append("uploadrate      : ");
            sb.append(transferRateRequest.getMaxUploadRate());
            sb.append("\n");
            sb.append("downloadrate    : ");
            sb.append(transferRateRequest.getMaxDownloadRate());
            sb.append("\n");
        } else {
            sb.append("uploadrate      : 0\n");
            sb.append("downloadrate    : 0\n");
        }
        sb.append('\n');
        ftpIoSession.write(new DefaultFtpReply(200, sb.toString()));
    }
}
