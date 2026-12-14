package com.google.android.libraries.navigation.internal.kz;

import androidx.annotation.BinderThread;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ k f28179g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public j(k kVar, int i7) {
        super(kVar, i7, null);
        this.f28179g = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.b
    protected final void a(com.google.android.libraries.navigation.internal.ku.a aVar) {
        this.f28179g.f28187g.a(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.b
    protected final boolean c() {
        this.f28179g.f28187g.a(com.google.android.libraries.navigation.internal.ku.a.f27841a);
        return true;
    }
}
