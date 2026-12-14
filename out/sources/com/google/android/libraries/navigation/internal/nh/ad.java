package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f29276a;

    public ad(WeakReference weakReference) {
        u uVar = (u) weakReference.get();
        boolean z6 = true;
        if (uVar != null && !(uVar instanceof t)) {
            z6 = false;
        }
        ar.k(z6);
        this.f29276a = weakReference;
    }

    public static final t b(u uVar) {
        ar.k(uVar instanceof t);
        return (t) uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(m mVar) {
        u uVar = (u) this.f29276a.get();
        if (uVar != null) {
            b(uVar).a(mVar);
        }
    }
}
