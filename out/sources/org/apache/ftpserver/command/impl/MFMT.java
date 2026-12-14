package org.apache.ftpserver.command.impl;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import i6.a;
import i6.b;
import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;
import org.apache.ftpserver.util.DateUtils;

/* JADX INFO: loaded from: classes8.dex */
public class MFMT extends AbstractCommand {
    private final a LOG = b.i(MFMT.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws IOException {
        FtpFile file;
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        if (argument == null || argument.trim().length() == 0) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MFMT.invalid", null));
            return;
        }
        String[] strArrSplit = argument.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, 2);
        if (strArrSplit.length != 2) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MFMT.invalid", null));
            return;
        }
        String strTrim = strArrSplit[0].trim();
        try {
            Date fTPDate = DateUtils.parseFTPDate(strTrim);
            String strTrim2 = strArrSplit[1].trim();
            try {
                file = ftpIoSession.getFileSystemView().getFile(strTrim2);
            } catch (Exception e7) {
                this.LOG.debug("Exception getting the file object: " + strTrim2, e7);
                file = null;
            }
            if (file != null && file.doesExist()) {
                if (!file.isFile()) {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MFMT.invalid", null));
                    return;
                }
                if (!file.setLastModified(fTPDate.getTime())) {
                    ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_450_REQUESTED_FILE_ACTION_NOT_TAKEN, "MFMT", strTrim2));
                    return;
                }
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_213_FILE_STATUS, "MFMT", "ModifyTime=" + strTrim + "; " + strTrim2));
                return;
            }
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "MFMT.filemissing", strTrim2));
        } catch (ParseException unused) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "MFMT.invalid", null));
        }
    }
}
