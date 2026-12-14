package com.google.android.libraries.navigation.internal.de;

import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22517e;

    public m(int i7, Class cls, k kVar, ap apVar) {
        super(cls, kVar, apVar);
        this.f22517e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f22517e;
        if (i7 == 0) {
            k kVar = (k) this.f26733b;
            com.google.android.libraries.navigation.internal.dd.f fVar = (com.google.android.libraries.navigation.internal.dd.f) aVar;
            com.google.android.libraries.navigation.internal.dd.c cVar = fVar.f22434a;
            com.google.android.libraries.navigation.internal.dd.c cVar2 = kVar.f22496z;
            kVar.f22496z = new com.google.android.libraries.navigation.internal.dd.c(fVar.f22434a);
            if (kVar.A || !kVar.f22496z.equals(cVar2)) {
                ((com.google.android.libraries.navigation.internal.gc.e) kVar.f22476f.a()).e(com.google.android.libraries.navigation.internal.aef.f.NETWORK_TYPE_CHANGED, kVar.f22496z.a());
                kVar.f22474d.a(new com.google.android.libraries.navigation.internal.dd.e());
                kVar.A = false;
            }
            kVar.i();
            return;
        }
        if (i7 == 1) {
            throw null;
        }
        if (i7 == 2) {
            throw null;
        }
        if (i7 != 3) {
            throw null;
        }
        k kVar2 = (k) this.f26733b;
        kVar2.f22491u = ((com.google.android.libraries.navigation.internal.rv.a) aVar).f34815a.a();
        kVar2.i();
    }
}
