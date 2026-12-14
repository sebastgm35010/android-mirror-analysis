package org.apache.ftpserver.command.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.util.HashMap;
import org.apache.ftpserver.command.AbstractCommand;
import org.apache.ftpserver.command.Command;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.impl.FtpIoSession;
import org.apache.ftpserver.impl.FtpServerContext;
import org.apache.ftpserver.impl.LocalizedFtpReply;

/* JADX INFO: loaded from: classes8.dex */
public class OPTS extends AbstractCommand {
    private static final HashMap<String, Command> COMMAND_MAP;
    private final a LOG = b.i(OPTS.class);

    static {
        HashMap<String, Command> map = new HashMap<>(16);
        COMMAND_MAP = map;
        map.put("OPTS_MLST", new OPTS_MLST());
        map.put("OPTS_UTF8", new OPTS_UTF8());
    }

    @Override // org.apache.ftpserver.command.Command
    public void execute(FtpIoSession ftpIoSession, FtpServerContext ftpServerContext, FtpRequest ftpRequest) throws FtpException, IOException {
        ftpIoSession.resetState();
        String argument = ftpRequest.getArgument();
        if (argument == null) {
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 501, "OPTS", null));
            return;
        }
        int iIndexOf = argument.indexOf(32);
        if (iIndexOf != -1) {
            argument = argument.substring(0, iIndexOf);
        }
        String upperCase = argument.toUpperCase();
        Command command = COMMAND_MAP.get("OPTS_" + upperCase);
        try {
            if (command != null) {
                command.execute(ftpIoSession, ftpServerContext, ftpRequest);
            } else {
                ftpIoSession.resetState();
                ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 502, "OPTS.not.implemented", upperCase));
            }
        } catch (Exception e7) {
            this.LOG.f("OPTS.execute()", e7);
            ftpIoSession.resetState();
            ftpIoSession.write(LocalizedFtpReply.translate(ftpIoSession, ftpRequest, ftpServerContext, 500, "OPTS", null));
        }
    }
}
