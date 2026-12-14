package com.google.android.libraries.navigation.internal.b;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f20436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f20437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa f20438f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f20440h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicInteger f20442j = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f20433a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PriorityBlockingQueue f20434b = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityBlockingQueue f20435c = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f20441i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f20443k = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m[] f20439g = new m[4];

    public w(c cVar, l lVar, aa aaVar) {
        this.f20436d = cVar;
        this.f20437e = lVar;
        this.f20438f = aaVar;
    }

    public t a(t tVar) {
        tVar.f20426h = this;
        synchronized (this.f20433a) {
            this.f20433a.add(tVar);
        }
        tVar.f20425g = Integer.valueOf(this.f20442j.incrementAndGet());
        tVar.f("add-to-queue");
        b(tVar, 0);
        if (tVar.f20427i) {
            this.f20434b.add(tVar);
        } else {
            this.f20435c.add(tVar);
        }
        return tVar;
    }

    final void b(t tVar, int i7) {
        synchronized (this.f20443k) {
            try {
                Iterator it = this.f20443k.iterator();
                while (it.hasNext()) {
                    ((u) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
