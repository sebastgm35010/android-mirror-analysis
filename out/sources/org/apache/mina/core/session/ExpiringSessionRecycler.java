package org.apache.mina.core.session;

import java.net.SocketAddress;
import org.apache.mina.util.ExpirationListener;
import org.apache.mina.util.ExpiringMap;

/* JADX INFO: loaded from: classes8.dex */
public class ExpiringSessionRecycler implements IoSessionRecycler {
    private ExpiringMap<SocketAddress, IoSession>.Expirer mapExpirer;
    private ExpiringMap<SocketAddress, IoSession> sessionMap;

    private class DefaultExpirationListener implements ExpirationListener<IoSession> {
        private DefaultExpirationListener() {
        }

        @Override // org.apache.mina.util.ExpirationListener
        public void expired(IoSession ioSession) {
            ioSession.closeNow();
        }
    }

    public ExpiringSessionRecycler() {
        this(60);
    }

    public int getExpirationInterval() {
        return this.sessionMap.getExpirationInterval();
    }

    public int getTimeToLive() {
        return this.sessionMap.getTimeToLive();
    }

    @Override // org.apache.mina.core.session.IoSessionRecycler
    public void put(IoSession ioSession) {
        this.mapExpirer.startExpiringIfNotStarted();
        SocketAddress remoteAddress = ioSession.getRemoteAddress();
        if (this.sessionMap.containsKey(remoteAddress)) {
            return;
        }
        this.sessionMap.put(remoteAddress, ioSession);
    }

    @Override // org.apache.mina.core.session.IoSessionRecycler
    public IoSession recycle(SocketAddress socketAddress) {
        return this.sessionMap.get(socketAddress);
    }

    @Override // org.apache.mina.core.session.IoSessionRecycler
    public void remove(IoSession ioSession) {
        this.sessionMap.remove(ioSession.getRemoteAddress());
    }

    public void setExpirationInterval(int i7) {
        this.sessionMap.setExpirationInterval(i7);
    }

    public void setTimeToLive(int i7) {
        this.sessionMap.setTimeToLive(i7);
    }

    public void stopExpiring() {
        this.mapExpirer.stopExpiring();
    }

    public ExpiringSessionRecycler(int i7) {
        this(i7, 1);
    }

    public ExpiringSessionRecycler(int i7, int i8) {
        ExpiringMap<SocketAddress, IoSession> expiringMap = new ExpiringMap<>(i7, i8);
        this.sessionMap = expiringMap;
        this.mapExpirer = expiringMap.getExpirer();
        this.sessionMap.addExpirationListener(new DefaultExpirationListener());
    }
}
