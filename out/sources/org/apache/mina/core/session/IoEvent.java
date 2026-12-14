package org.apache.mina.core.session;

import com.umeng.analytics.pro.f;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class IoEvent implements Runnable {
    private final Object parameter;
    private final IoSession session;
    private final IoEventType type;

    /* JADX INFO: renamed from: org.apache.mina.core.session.IoEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$mina$core$session$IoEventType;

        static {
            int[] iArr = new int[IoEventType.values().length];
            $SwitchMap$org$apache$mina$core$session$IoEventType = iArr;
            try {
                iArr[IoEventType.MESSAGE_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.MESSAGE_SENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.EXCEPTION_CAUGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.SESSION_IDLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.SESSION_OPENED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.SESSION_CREATED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$IoEventType[IoEventType.SESSION_CLOSED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public IoEvent(IoEventType ioEventType, IoSession ioSession, Object obj) {
        if (ioEventType == null) {
            throw new IllegalArgumentException("type");
        }
        if (ioSession == null) {
            throw new IllegalArgumentException(f.aC);
        }
        this.type = ioEventType;
        this.session = ioSession;
        this.parameter = obj;
    }

    public void fire() {
        switch (AnonymousClass1.$SwitchMap$org$apache$mina$core$session$IoEventType[getType().ordinal()]) {
            case 1:
                getSession().getFilterChain().fireMessageReceived(getParameter());
                return;
            case 2:
                getSession().getFilterChain().fireMessageSent((WriteRequest) getParameter());
                return;
            case 3:
                getSession().getFilterChain().fireFilterWrite((WriteRequest) getParameter());
                return;
            case 4:
                getSession().getFilterChain().fireFilterClose();
                return;
            case 5:
                getSession().getFilterChain().fireExceptionCaught((Throwable) getParameter());
                return;
            case 6:
                getSession().getFilterChain().fireSessionIdle((IdleStatus) getParameter());
                return;
            case 7:
                getSession().getFilterChain().fireSessionOpened();
                return;
            case 8:
                getSession().getFilterChain().fireSessionCreated();
                return;
            case 9:
                getSession().getFilterChain().fireSessionClosed();
                return;
            default:
                throw new IllegalArgumentException("Unknown event type: " + getType());
        }
    }

    public Object getParameter() {
        return this.parameter;
    }

    public IoSession getSession() {
        return this.session;
    }

    public IoEventType getType() {
        return this.type;
    }

    @Override // java.lang.Runnable
    public void run() {
        fire();
    }

    public String toString() {
        if (getParameter() == null) {
            return "[" + getSession() + "] " + getType().name();
        }
        return "[" + getSession() + "] " + getType().name() + ": " + getParameter();
    }
}
