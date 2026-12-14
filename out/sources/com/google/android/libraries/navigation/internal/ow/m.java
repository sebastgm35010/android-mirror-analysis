package com.google.android.libraries.navigation.internal.ow;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class m implements com.google.android.libraries.navigation.internal.ok.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30899e = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.m");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ok.f f30900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f30901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30902c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f30904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.b f30905g = new l(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f30903d = null;

    public m(View view, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ok.f fVar, Executor executor) {
        this.f30901b = view;
        this.f30902c = tVar;
        this.f30900a = fVar;
        this.f30904f = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.e
    public final void a() {
        e();
    }

    @Override // com.google.android.libraries.navigation.internal.ok.e
    public final void b(final com.google.android.libraries.navigation.internal.ol.d dVar) {
        this.f30904f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.k
            @Override // java.lang.Runnable
            public final void run() {
                HashSet hashSet = new HashSet();
                m mVar = this.f30896a;
                synchronized (mVar) {
                    try {
                        Set set = mVar.f30903d;
                        if (set != null) {
                            hashSet.addAll(set);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.ok.d) it.next()).f();
                }
                mVar.e();
            }
        });
    }

    public final void c() {
        Set set;
        synchronized (this) {
            set = this.f30903d;
        }
        this.f30900a.f(set == null ? null : this);
    }

    public final void d(com.google.android.libraries.navigation.internal.oj.c cVar) {
        com.google.android.libraries.navigation.internal.ya.ar.l(true, "GmmCamera moved during a cancellation");
        com.google.android.libraries.navigation.internal.ya.ca.a(true);
        synchronized (this) {
        }
        c();
        cVar.a(this.f30905g);
    }

    public final synchronized void e() {
        c();
    }
}
