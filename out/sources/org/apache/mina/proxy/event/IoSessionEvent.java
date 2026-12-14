package org.apache.mina.proxy.event;

import com.mapbox.search.result.SearchAddress;
import i6.a;
import i6.b;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public class IoSessionEvent {
    private static final a logger = b.i(IoSessionEvent.class);
    private final IoFilter.NextFilter nextFilter;
    private final IoSession session;
    private IdleStatus status;
    private final IoSessionEventType type;

    /* JADX INFO: renamed from: org.apache.mina.proxy.event.IoSessionEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$mina$proxy$event$IoSessionEventType;

        static {
            int[] iArr = new int[IoSessionEventType.values().length];
            $SwitchMap$org$apache$mina$proxy$event$IoSessionEventType = iArr;
            try {
                iArr[IoSessionEventType.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$mina$proxy$event$IoSessionEventType[IoSessionEventType.OPENED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$mina$proxy$event$IoSessionEventType[IoSessionEventType.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$mina$proxy$event$IoSessionEventType[IoSessionEventType.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public IoSessionEvent(IoFilter.NextFilter nextFilter, IoSession ioSession, IoSessionEventType ioSessionEventType) {
        this.nextFilter = nextFilter;
        this.session = ioSession;
        this.type = ioSessionEventType;
    }

    public void deliverEvent() {
        logger.l("Delivering event {}", this);
        deliverEvent(this.nextFilter, this.session, this.type, this.status);
    }

    public IoFilter.NextFilter getNextFilter() {
        return this.nextFilter;
    }

    public IoSession getSession() {
        return this.session;
    }

    public IdleStatus getStatus() {
        return this.status;
    }

    public IoSessionEventType getType() {
        return this.type;
    }

    public String toString() {
        return IoSessionEvent.class.getSimpleName() + '@' + Integer.toHexString(hashCode()) + " - [ " + this.session + SearchAddress.SEPARATOR + this.type + ']';
    }

    private static void deliverEvent(IoFilter.NextFilter nextFilter, IoSession ioSession, IoSessionEventType ioSessionEventType, IdleStatus idleStatus) {
        int i7 = AnonymousClass1.$SwitchMap$org$apache$mina$proxy$event$IoSessionEventType[ioSessionEventType.ordinal()];
        if (i7 == 1) {
            nextFilter.sessionCreated(ioSession);
            return;
        }
        if (i7 == 2) {
            nextFilter.sessionOpened(ioSession);
        } else if (i7 == 3) {
            nextFilter.sessionIdle(ioSession, idleStatus);
        } else {
            if (i7 != 4) {
                return;
            }
            nextFilter.sessionClosed(ioSession);
        }
    }

    public IoSessionEvent(IoFilter.NextFilter nextFilter, IoSession ioSession, IdleStatus idleStatus) {
        this(nextFilter, ioSession, IoSessionEventType.IDLE);
        this.status = idleStatus;
    }
}
