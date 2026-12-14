package org.apache.ftpserver.command.impl;

import java.io.IOException;
import java.util.List;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class LANG extends AbstractCommand {
    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        if (argument == null) {
            ftpIoSession.setLanguage(null);
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "LANG", null));
            return;
        }
        String lowerCase = argument.toLowerCase();
        List<String> availableLanguages = ftpServerContext.getMessageResource().getAvailableLanguages();
        if (availableLanguages != null) {
            for (int i7 = 0; i7 < availableLanguages.size(); i7++) {
                if (availableLanguages.get(i7).equals(lowerCase)) {
                    ftpIoSession.setLanguage(lowerCase);
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 200, "LANG", null));
                    return;
                }
            }
        }
        ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 504, "LANG", null));
    }
}
