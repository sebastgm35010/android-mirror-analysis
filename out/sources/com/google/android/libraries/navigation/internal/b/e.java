package com.google.android.libraries.navigation.internal.b;

import android.os.Process;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f20388b = ag.f20372b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue f20389a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BlockingQueue f20390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f20391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aa f20392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f20393f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ah f20394g;

    public e(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, c cVar, aa aaVar) {
        this.f20390c = blockingQueue;
        this.f20389a = blockingQueue2;
        this.f20391d = cVar;
        this.f20392e = aaVar;
        this.f20394g = new ah(this, blockingQueue2, aaVar);
    }

    private void b() throws InterruptedException {
        List arrayList;
        List list;
        t tVar = (t) this.f20390c.take();
        tVar.f("cache-queue-take");
        tVar.l(1);
        try {
            if (tVar.n()) {
                tVar.i("cache-discard-canceled");
            } else {
                b bVarA = this.f20391d.a(tVar.d());
                if (bVarA == null) {
                    tVar.f("cache-miss");
                    if (!this.f20394g.b(tVar)) {
                        this.f20389a.put(tVar);
                    }
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (bVarA.a(jCurrentTimeMillis)) {
                        tVar.f("cache-hit-expired");
                        tVar.f20429k = bVarA;
                        if (!this.f20394g.b(tVar)) {
                            this.f20389a.put(tVar);
                        }
                    } else {
                        tVar.f("cache-hit");
                        byte[] bArr = bVarA.f20378a;
                        Map map = bVarA.f20384g;
                        if (map == null) {
                            list = null;
                        } else {
                            if (map.isEmpty()) {
                                arrayList = Collections.emptyList();
                            } else {
                                arrayList = new ArrayList(map.size());
                                for (Map.Entry entry : map.entrySet()) {
                                    arrayList.add(new k((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                            list = arrayList;
                        }
                        z zVarB = tVar.b(new o(200, bArr, map, list, false));
                        tVar.f("cache-hit-parsed");
                        if (!zVarB.a()) {
                            tVar.f("cache-parsing-failed");
                            this.f20391d.d(tVar.d());
                            tVar.f20429k = null;
                            if (!this.f20394g.b(tVar)) {
                                this.f20389a.put(tVar);
                            }
                        } else if (bVarA.f20383f < jCurrentTimeMillis) {
                            tVar.f("cache-hit-refresh-needed");
                            tVar.f20429k = bVarA;
                            zVarB.f20447d = true;
                            if (this.f20394g.b(tVar)) {
                                this.f20392e.b(tVar, zVarB);
                            } else {
                                aa aaVar = this.f20392e;
                                d dVar = new d(this, tVar);
                                if (com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aae.v.f6201c, 3)) {
                                    com.google.android.libraries.navigation.internal.aae.v.e(tVar);
                                    com.google.android.libraries.navigation.internal.aae.v.f(zVarB);
                                }
                                if (tVar.f20427i && zVarB.a()) {
                                    ((com.google.android.libraries.navigation.internal.aae.k) aaVar).f6144a.put(tVar.f20421c, zVarB);
                                }
                                ((com.google.android.libraries.navigation.internal.aae.k) aaVar).f6145b.c(tVar, zVarB, dVar);
                            }
                        } else {
                            this.f20392e.b(tVar, zVarB);
                        }
                    }
                }
            }
        } finally {
            tVar.l(2);
        }
    }

    public final void a() {
        this.f20393f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f20388b) {
            ag.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f20391d.b();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f20393f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                ag.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
