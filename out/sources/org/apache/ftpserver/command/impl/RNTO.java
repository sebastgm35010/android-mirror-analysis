package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedRenameFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class RNTO extends AbstractCommand {
    private final a LOG = b.i(RNTO.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpFile file;
        try {
            String argument = ftpRequest.getArgument();
            if (argument == null) {
                ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "RNTO", null, null, null));
                ftpIoSession.resetState();
                return;
            }
            FtpFile renameFrom = ftpIoSession.getRenameFrom();
            if (renameFrom == null) {
                ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 503, "RNTO", null, null, null));
                ftpIoSession.resetState();
                return;
            }
            try {
                file = ftpIoSession.getFileSystemView().getFile(argument);
            } catch (Exception e7) {
                this.LOG.debug("Exception getting file object", e7);
                file = null;
            }
            if (file == null) {
                ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_553_REQUESTED_ACTION_NOT_TAKEN_FILE_NAME_NOT_ALLOWED, "RNTO.invalid", null, renameFrom, file));
                ftpIoSession.resetState();
                return;
            }
            String absolutePath = file.getAbsolutePath();
            if (!file.isWritable()) {
                ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_553_REQUESTED_ACTION_NOT_TAKEN_FILE_NAME_NOT_ALLOWED, "RNTO.permission", null, renameFrom, file));
                ftpIoSession.resetState();
            } else {
                if (!renameFrom.doesExist()) {
                    ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_553_REQUESTED_ACTION_NOT_TAKEN_FILE_NAME_NOT_ALLOWED, "RNTO.missing", null, renameFrom, file));
                    ftpIoSession.resetState();
                    return;
                }
                String absolutePath2 = renameFrom.getAbsolutePath();
                if (renameFrom.move(file)) {
                    ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 250, "RNTO", absolutePath, renameFrom, file));
                    this.LOG.h("File rename from \"{}\" to \"{}\"", absolutePath2, file.getAbsolutePath());
                } else {
                    ftpIoSession.write(LocalizedRenameFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_553_REQUESTED_ACTION_NOT_TAKEN_FILE_NAME_NOT_ALLOWED, "RNTO", absolutePath, renameFrom, file));
                }
                ftpIoSession.resetState();
            }
        } catch (Throwable th) {
            ftpIoSession.resetState();
            throw th;
        }
    }
}
