package com.google.android.libraries.navigation.internal.ly;

import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kv.ac;

/* JADX INFO: loaded from: classes4.dex */
final class j extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f28641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kw.m f28642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f28643c;

    public j(f fVar, com.google.android.libraries.navigation.internal.kw.m mVar, l lVar) {
        this.f28641a = fVar;
        this.f28642b = mVar;
        this.f28643c = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ly.h, com.google.android.libraries.navigation.internal.ly.b
    public final void b(ac acVar) {
        if (acVar.b()) {
            this.f28642b.f();
        } else {
            this.f28642b.f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ly.h, com.google.android.libraries.navigation.internal.ly.b
    public final void c(ac acVar) throws RemoteException {
        if (!acVar.b()) {
            this.f28642b.f();
            return;
        }
        l lVar = this.f28643c;
        if (lVar == null) {
            this.f28642b.f();
        } else {
            this.f28641a.f(lVar, this);
        }
    }
}
