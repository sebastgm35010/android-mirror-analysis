package com.google.android.libraries.navigation.internal.aeu;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class aa implements db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f18495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f18496b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f18499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.cp f18500f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.aj f18497c = com.google.android.libraries.navigation.internal.aer.aj.a(aa.class, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18498d = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Collection f18501g = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile z f18502h = new z(null);

    public aa(Executor executor, com.google.android.libraries.navigation.internal.aer.cp cpVar) {
        this.f18499e = executor;
        this.f18500f = cpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public final Runnable a(da daVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.al
    public final com.google.android.libraries.navigation.internal.aer.aj b() {
        return this.f18497c;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.db
    public final void c(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        throw null;
    }

    final void d(com.google.android.libraries.navigation.internal.aer.ax axVar) {
        synchronized (this.f18498d) {
            com.google.android.libraries.navigation.internal.aer.cl clVar = this.f18502h.f18866a;
            this.f18502h = new z(null);
            if (axVar != null && e()) {
                ArrayList arrayList = new ArrayList(this.f18501g);
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.size() > 0) {
                    com.google.android.libraries.navigation.internal.aer.at atVar = ((y) arrayList.get(0)).f18865a;
                    throw null;
                }
                synchronized (this.f18498d) {
                    try {
                        if (e()) {
                            this.f18501g.removeAll(arrayList2);
                            if (this.f18501g.isEmpty()) {
                                this.f18501g = new LinkedHashSet();
                            }
                            if (!e()) {
                                this.f18500f.c(this.f18495a);
                                com.google.android.libraries.navigation.internal.aer.cl clVar2 = this.f18502h.f18866a;
                            }
                            this.f18500f.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final boolean e() {
        boolean z6;
        synchronized (this.f18498d) {
            z6 = !this.f18501g.isEmpty();
        }
        return z6;
    }
}
