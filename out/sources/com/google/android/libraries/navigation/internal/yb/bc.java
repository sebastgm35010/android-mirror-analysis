package com.google.android.libraries.navigation.internal.yb;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class bc extends WeakReference implements ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bj f39639a;

    public bc(ReferenceQueue referenceQueue, Object obj, bj bjVar) {
        super(obj, referenceQueue);
        this.f39639a = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final int a() {
        return 1;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final ax b(ReferenceQueue referenceQueue, Object obj, bj bjVar) {
        return new bc(referenceQueue, obj, bjVar);
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final bj c() {
        return this.f39639a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final Object d() {
        return get();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final void e(Object obj) {
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final boolean g() {
        return false;
    }
}
