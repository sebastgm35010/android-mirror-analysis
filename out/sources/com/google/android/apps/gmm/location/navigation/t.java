package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2696e;

    public t(int i7, Class cls, r rVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, rVar, apVar);
        this.f2696e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f2696e;
        if (i7 == 0) {
            ((r) this.f26733b).e((com.google.android.libraries.navigation.internal.p002do.ad) aVar);
            return;
        }
        if (i7 == 1) {
            ((r) this.f26733b).c((com.google.android.libraries.navigation.internal.p002do.p) aVar);
        } else if (i7 != 2) {
            ((r) this.f26733b).d((com.google.android.libraries.navigation.internal.di.p) aVar);
        } else {
            ((r) this.f26733b).i();
        }
    }
}
