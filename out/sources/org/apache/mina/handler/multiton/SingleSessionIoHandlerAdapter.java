package org.apache.mina.handler.multiton;

import com.umeng.analytics.pro.f;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SingleSessionIoHandlerAdapter implements SingleSessionIoHandler {
    private final IoSession session;

    public SingleSessionIoHandlerAdapter(IoSession ioSession) {
        if (ioSession == null) {
            throw new IllegalArgumentException(f.aC);
        }
        this.session = ioSession;
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void exceptionCaught(Throwable th) throws Exception {
    }

    protected IoSession getSession() {
        return this.session;
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void inputClosed(IoSession ioSession) {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void messageReceived(Object obj) throws Exception {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void messageSent(Object obj) throws Exception {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void sessionClosed() throws Exception {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void sessionCreated() throws Exception {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void sessionIdle(IdleStatus idleStatus) throws Exception {
    }

    @Override // org.apache.mina.handler.multiton.SingleSessionIoHandler
    public void sessionOpened() throws Exception {
    }
}
