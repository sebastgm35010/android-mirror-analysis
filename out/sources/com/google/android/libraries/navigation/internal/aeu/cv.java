package com.google.android.libraries.navigation.internal.aeu;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class cv extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f18715a = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final RuntimeException f18716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue f18717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentMap f18718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Reference f18720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f18721g;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f18716b = runtimeException;
    }

    public cv(cw cwVar, com.google.android.libraries.navigation.internal.aer.bd bdVar, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(cwVar, referenceQueue);
        this.f18721g = new AtomicBoolean();
        this.f18720f = new SoftReference(f18715a ? new RuntimeException("ManagedChannel allocation site") : f18716b);
        this.f18719e = bdVar.toString();
        this.f18717c = referenceQueue;
        this.f18718d = concurrentMap;
        concurrentMap.put(this, this);
        a(referenceQueue);
    }

    static void a(ReferenceQueue referenceQueue) {
        while (true) {
            cv cvVar = (cv) referenceQueue.poll();
            if (cvVar == null) {
                return;
            }
            RuntimeException runtimeException = (RuntimeException) cvVar.f18720f.get();
            cvVar.b();
            if (!cvVar.f18721g.get()) {
                Level level = Level.SEVERE;
                Logger logger = cw.f18722a;
                if (logger.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                    logRecord.setLoggerName(logger.getName());
                    logRecord.setParameters(new Object[]{cvVar.f18719e});
                    logRecord.setThrown(runtimeException);
                    logger.log(logRecord);
                }
            }
        }
    }

    private final void b() {
        super.clear();
        this.f18718d.remove(this);
        this.f18720f.clear();
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        b();
        a(this.f18717c);
    }
}
