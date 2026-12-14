package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.ftplet.FileSystemView;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpFile;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFileActionFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class CWD extends AbstractCommand {
    private final a LOG = b.i(CWD.class);

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        boolean zChangeWorkingDirectory;
        ftpIoSession.resetState();
        String argument = ftpRequest.hasArgument() ? ftpRequest.getArgument() : "/";
        FileSystemView fileSystemView = ftpIoSession.getFileSystemView();
        try {
            zChangeWorkingDirectory = fileSystemView.changeWorkingDirectory(argument);
        } catch (Exception e7) {
            this.LOG.debug("Failed to change directory in file system", e7);
            zChangeWorkingDirectory = false;
        }
        FtpFile workingDirectory = fileSystemView.getWorkingDirectory();
        if (zChangeWorkingDirectory) {
            ftpIoSession.write(LocalizedFileActionFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 250, "CWD", workingDirectory.getAbsolutePath(), workingDirectory));
        } else {
            ftpIoSession.write(LocalizedFileActionFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, FtpReply.REPLY_550_REQUESTED_ACTION_NOT_TAKEN, "CWD", null, workingDirectory));
        }
    }
}
