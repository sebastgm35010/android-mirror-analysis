package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f30554a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yc.eg f30555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f30557d;

    public dd(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        this.f30555b = lr.f40142a;
        this.f30556c = true;
        this.f30557d = aaVar;
    }

    public final synchronized com.google.android.libraries.navigation.internal.yc.eg a() {
        return this.f30555b;
    }

    public final synchronized boolean b(Object obj) {
        boolean zAdd;
        zAdd = this.f30554a.add(obj);
        this.f30556c |= zAdd;
        return zAdd;
    }

    public final synchronized boolean c(Object obj) {
        boolean zRemove;
        zRemove = this.f30554a.remove(obj);
        this.f30556c |= zRemove;
        return zRemove;
    }

    public final synchronized void d() {
        if (this.f30556c) {
            this.f30555b = (com.google.android.libraries.navigation.internal.yc.eg) this.f30557d.a(this.f30554a);
            this.f30556c = false;
        }
    }
}
