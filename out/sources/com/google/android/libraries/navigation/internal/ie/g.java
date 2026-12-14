package com.google.android.libraries.navigation.internal.ie;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.m f26246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f26247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f26248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentMap f26249d = new ConcurrentHashMap();

    @VisibleForTesting(otherwise = 4)
    public g(i iVar, Executor executor, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        this.f26246a = iVar.a();
        this.f26247b = aaVar;
        this.f26248c = executor;
    }

    public final com.google.android.libraries.navigation.internal.ya.an a() {
        com.google.android.libraries.navigation.internal.gk.d dVar = (com.google.android.libraries.navigation.internal.gk.d) this.f26246a.c();
        return dVar == null ? com.google.android.libraries.navigation.internal.ya.a.f39427a : com.google.android.libraries.navigation.internal.ya.an.h(dVar);
    }

    public final bh b() {
        com.google.android.libraries.navigation.internal.ya.an anVarA = a();
        return anVarA.g() ? ax.g(anVarA.c()) : com.google.android.libraries.navigation.internal.xw.a.a(this.f26246a.d()).b(this.f26247b, this.f26248c);
    }

    public final void c(com.google.android.libraries.navigation.internal.p003if.g gVar, Executor executor) {
        f fVar = new f(this, gVar);
        this.f26246a.e(fVar, executor);
        this.f26249d.put(gVar, fVar);
    }

    public final void d(com.google.android.libraries.navigation.internal.p003if.g gVar) {
        com.google.android.libraries.navigation.internal.nh.t tVar = (com.google.android.libraries.navigation.internal.nh.t) this.f26249d.remove(gVar);
        if (tVar != null) {
            this.f26246a.h(tVar);
        }
    }
}
