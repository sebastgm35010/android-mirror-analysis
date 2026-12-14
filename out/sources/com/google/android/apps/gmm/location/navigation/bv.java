package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class bv extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2599e;

    public bv(int i7, Class cls, bt btVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, btVar, apVar);
        this.f2599e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f2599e;
        if (i7 == 0) {
            bt btVar = (bt) this.f26733b;
            com.google.android.libraries.navigation.internal.rv.a aVar2 = (com.google.android.libraries.navigation.internal.rv.a) aVar;
            SnappingTracerJni snappingTracerJni = btVar.f2597i;
            if (snappingTracerJni != null) {
                snappingTracerJni.b(aVar2.f34815a.a(), btVar.f2592d.c());
                return;
            }
            return;
        }
        if (i7 == 1) {
            ((bt) this.f26733b).g((com.google.android.libraries.navigation.internal.rq.d) aVar);
            return;
        }
        if (i7 == 2) {
            ((bt) this.f26733b).h((com.google.android.libraries.navigation.internal.rq.e) aVar);
            return;
        }
        if (i7 == 3) {
            ((bt) this.f26733b).f((com.google.android.libraries.navigation.internal.rq.c) aVar);
        } else if (i7 == 4) {
            ((bt) this.f26733b).i((com.google.android.libraries.navigation.internal.sp.b) aVar);
        } else {
            ((bt) this.f26733b).j();
        }
    }
}
