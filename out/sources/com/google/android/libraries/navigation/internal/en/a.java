package com.google.android.libraries.navigation.internal.en;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public er f24018a;

    @Override // com.google.android.libraries.navigation.internal.en.l
    public final m a() {
        if (this.f24018a != null) {
            return new b(this.f24018a);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.en.l
    public final void b(p... pVarArr) {
        this.f24018a = er.p(pVarArr);
    }
}
