package org.apache.mina.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.future.WriteFuture;
import org.apache.mina.core.session.IoSession;

/* JADX INFO: loaded from: classes8.dex */
public final class IoUtil {
    private static final IoSession[] EMPTY_SESSIONS = new IoSession[0];

    private IoUtil() {
    }

    public static void await(Iterable<? extends IoFuture> iterable) throws InterruptedException {
        Iterator<? extends IoFuture> it = iterable.iterator();
        while (it.hasNext()) {
            it.next().await();
        }
    }

    private static boolean await0(Iterable<? extends IoFuture> iterable, long j7, boolean z6) throws InterruptedException {
        boolean zAwait;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = j7 <= 0 ? 0L : System.currentTimeMillis();
        Iterator<? extends IoFuture> it = iterable.iterator();
        long j8 = j7;
        boolean z7 = true;
        while (it.hasNext()) {
            IoFuture next = it.next();
            while (true) {
                zAwait = z6 ? next.await(j8) : next.awaitUninterruptibly(j8);
                jCurrentTimeMillis = j7 - (System.currentTimeMillis() - jCurrentTimeMillis2);
                if (zAwait || jCurrentTimeMillis <= 0 || zAwait) {
                    break;
                }
                j8 = jCurrentTimeMillis;
            }
            if (jCurrentTimeMillis <= 0) {
                z7 = zAwait;
                break;
            }
            z7 = zAwait;
            j8 = jCurrentTimeMillis;
        }
        return z7 && !it.hasNext();
    }

    public static void awaitUninterruptably(Iterable<? extends IoFuture> iterable) {
        Iterator<? extends IoFuture> it = iterable.iterator();
        while (it.hasNext()) {
            it.next().awaitUninterruptibly();
        }
    }

    public static boolean awaitUninterruptibly(Iterable<? extends IoFuture> iterable, long j7, TimeUnit timeUnit) {
        return awaitUninterruptibly(iterable, timeUnit.toMillis(j7));
    }

    public static List<WriteFuture> broadcast(Object obj, Collection<IoSession> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        broadcast(obj, collection.iterator(), arrayList);
        return arrayList;
    }

    public static boolean awaitUninterruptibly(Iterable<? extends IoFuture> iterable, long j7) {
        try {
            return await0(iterable, j7, false);
        } catch (InterruptedException unused) {
            throw new InternalError();
        }
    }

    public static boolean await(Iterable<? extends IoFuture> iterable, long j7, TimeUnit timeUnit) throws InterruptedException {
        return await(iterable, timeUnit.toMillis(j7));
    }

    public static List<WriteFuture> broadcast(Object obj, Iterable<IoSession> iterable) {
        ArrayList arrayList = new ArrayList();
        broadcast(obj, iterable.iterator(), arrayList);
        return arrayList;
    }

    public static boolean await(Iterable<? extends IoFuture> iterable, long j7) throws InterruptedException {
        return await0(iterable, j7, true);
    }

    public static List<WriteFuture> broadcast(Object obj, Iterator<IoSession> it) {
        ArrayList arrayList = new ArrayList();
        broadcast(obj, it, arrayList);
        return arrayList;
    }

    public static List<WriteFuture> broadcast(Object obj, IoSession... ioSessionArr) {
        if (ioSessionArr == null) {
            ioSessionArr = EMPTY_SESSIONS;
        }
        ArrayList arrayList = new ArrayList(ioSessionArr.length);
        int i7 = 0;
        if (obj instanceof IoBuffer) {
            int length = ioSessionArr.length;
            while (i7 < length) {
                arrayList.add(ioSessionArr[i7].write(((IoBuffer) obj).duplicate()));
                i7++;
            }
        } else {
            int length2 = ioSessionArr.length;
            while (i7 < length2) {
                arrayList.add(ioSessionArr[i7].write(obj));
                i7++;
            }
        }
        return arrayList;
    }

    private static void broadcast(Object obj, Iterator<IoSession> it, Collection<WriteFuture> collection) {
        if (obj instanceof IoBuffer) {
            while (it.hasNext()) {
                collection.add(it.next().write(((IoBuffer) obj).duplicate()));
            }
        } else {
            while (it.hasNext()) {
                collection.add(it.next().write(obj));
            }
        }
    }
}
