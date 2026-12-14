package com.google.android.libraries.navigation.internal.ze;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
abstract class r extends d.i {
    private static final bg Cw = new bg(r.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f42406a;
    public volatile int remaining;
    public volatile Set<Throwable> seenExceptions = null;

    static {
        Throwable th;
        o qVar;
        try {
            qVar = new p(AtomicReferenceFieldUpdater.newUpdater(r.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(r.class, "remaining"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            qVar = new q();
        }
        Throwable th3 = th;
        f42406a = qVar;
        if (th3 != null) {
            Cw.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
    }

    public r(int i7) {
        this.remaining = i7;
    }

    public abstract void f(Set set);
}
