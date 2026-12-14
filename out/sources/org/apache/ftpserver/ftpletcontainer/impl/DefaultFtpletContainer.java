package org.apache.ftpserver.ftpletcontainer.impl;

import i6.a;
import i6.b;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.ftpserver.ftplet.FtpException;
import org.apache.ftpserver.ftplet.FtpReply;
import org.apache.ftpserver.ftplet.FtpRequest;
import org.apache.ftpserver.ftplet.FtpSession;
import org.apache.ftpserver.ftplet.Ftplet;
import org.apache.ftpserver.ftplet.FtpletContext;
import org.apache.ftpserver.ftplet.FtpletResult;
import org.apache.ftpserver.ftpletcontainer.FtpletContainer;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultFtpletContainer implements FtpletContainer {
    private final a LOG;
    private final Map<String, Ftplet> ftplets;

    public DefaultFtpletContainer() {
        this(new ConcurrentHashMap());
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public FtpletResult afterCommand(FtpSession ftpSession, FtpRequest ftpRequest, FtpReply ftpReply) throws FtpException, IOException {
        FtpletResult ftpletResultAfterCommand = FtpletResult.DEFAULT;
        Iterator<Map.Entry<String, Ftplet>> it = this.ftplets.entrySet().iterator();
        while (it.hasNext()) {
            ftpletResultAfterCommand = it.next().getValue().afterCommand(ftpSession, ftpRequest, ftpReply);
            if (ftpletResultAfterCommand == null) {
                ftpletResultAfterCommand = FtpletResult.DEFAULT;
            }
            if (ftpletResultAfterCommand != FtpletResult.DEFAULT) {
                break;
            }
        }
        return ftpletResultAfterCommand;
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public FtpletResult beforeCommand(FtpSession ftpSession, FtpRequest ftpRequest) throws FtpException, IOException {
        FtpletResult ftpletResultBeforeCommand = FtpletResult.DEFAULT;
        Iterator<Map.Entry<String, Ftplet>> it = this.ftplets.entrySet().iterator();
        while (it.hasNext()) {
            ftpletResultBeforeCommand = it.next().getValue().beforeCommand(ftpSession, ftpRequest);
            if (ftpletResultBeforeCommand == null) {
                ftpletResultBeforeCommand = FtpletResult.DEFAULT;
            }
            if (ftpletResultBeforeCommand != FtpletResult.DEFAULT) {
                break;
            }
        }
        return ftpletResultBeforeCommand;
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public void destroy() {
        for (Map.Entry<String, Ftplet> entry : this.ftplets.entrySet()) {
            try {
                entry.getValue().destroy();
            } catch (Exception e7) {
                this.LOG.error(entry.getKey() + " :: FtpletHandler.destroy()", e7);
            }
        }
    }

    @Override // org.apache.ftpserver.ftpletcontainer.FtpletContainer
    public synchronized Ftplet getFtplet(String str) {
        if (str == null) {
            return null;
        }
        return this.ftplets.get(str);
    }

    @Override // org.apache.ftpserver.ftpletcontainer.FtpletContainer
    public synchronized Map<String, Ftplet> getFtplets() {
        return this.ftplets;
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public synchronized void init(FtpletContext ftpletContext) throws FtpException {
        Iterator<Map.Entry<String, Ftplet>> it = this.ftplets.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().init(ftpletContext);
        }
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public FtpletResult onConnect(FtpSession ftpSession) throws FtpException, IOException {
        FtpletResult ftpletResultOnConnect = FtpletResult.DEFAULT;
        Iterator<Map.Entry<String, Ftplet>> it = this.ftplets.entrySet().iterator();
        while (it.hasNext()) {
            ftpletResultOnConnect = it.next().getValue().onConnect(ftpSession);
            if (ftpletResultOnConnect == null) {
                ftpletResultOnConnect = FtpletResult.DEFAULT;
            }
            if (ftpletResultOnConnect != FtpletResult.DEFAULT) {
                break;
            }
        }
        return ftpletResultOnConnect;
    }

    @Override // org.apache.ftpserver.ftplet.Ftplet
    public FtpletResult onDisconnect(FtpSession ftpSession) throws FtpException, IOException {
        FtpletResult ftpletResultOnDisconnect = FtpletResult.DEFAULT;
        Iterator<Map.Entry<String, Ftplet>> it = this.ftplets.entrySet().iterator();
        while (it.hasNext()) {
            ftpletResultOnDisconnect = it.next().getValue().onDisconnect(ftpSession);
            if (ftpletResultOnDisconnect == null) {
                ftpletResultOnDisconnect = FtpletResult.DEFAULT;
            }
            if (ftpletResultOnDisconnect != FtpletResult.DEFAULT) {
                break;
            }
        }
        return ftpletResultOnDisconnect;
    }

    public DefaultFtpletContainer(Map<String, Ftplet> map) {
        this.LOG = b.i(DefaultFtpletContainer.class);
        this.ftplets = map;
    }
}
