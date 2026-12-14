package com.google.android.libraries.navigation.internal.mq;

import android.os.Process;
import androidx.collection.ArrayMap;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReferenceQueue f29004a = new ReferenceQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Thread f29005c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f29006b = new ArrayMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f29007d = new j();

    static {
        Thread thread = new Thread(new Runnable() { // from class: com.google.android.libraries.navigation.internal.mq.h
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue = l.f29004a;
                try {
                    Process.setThreadPriority(10);
                    while (true) {
                        try {
                            Reference referenceRemove = l.f29004a.remove();
                            if (referenceRemove instanceof k) {
                                ((k) referenceRemove).a();
                            }
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                } catch (SecurityException e7) {
                    System.out.println("SecurityException while setting priority for Curvular WeakIdentityMap.cleanupThread. Continuing with default priority: ".concat(e7.toString()));
                }
            }
        }, "weak-identity-map-cleanup-thread");
        f29005c = thread;
        thread.start();
    }

    public static boolean b(i iVar, i iVar2) {
        Object obj = iVar.get();
        return obj != null && obj == iVar2.get();
    }

    public final Object a(Object obj) {
        Object obj2;
        if (obj == null) {
            return null;
        }
        synchronized (this.f29006b) {
            try {
                try {
                    Map map = this.f29006b;
                    j jVar = this.f29007d;
                    jVar.f29001a = obj;
                    obj2 = map.get(jVar);
                    this.f29007d.a();
                } catch (Throwable th) {
                    this.f29007d.a();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj2;
    }
}
