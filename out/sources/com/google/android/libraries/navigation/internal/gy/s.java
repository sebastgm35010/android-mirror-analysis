package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25554e;

    public s(int i7, Class cls, q qVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, qVar, apVar);
        this.f25554e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.gt.b bVarC;
        by byVar;
        int i7 = this.f25554e;
        if (i7 != 0) {
            if (i7 != 1) {
                ((q) this.f26733b).f25548d = ((com.google.android.libraries.navigation.internal.di.af) aVar).d();
                return;
            } else {
                ((q) this.f26733b).f25547c = (com.google.android.libraries.navigation.internal.di.aj) ((com.google.android.libraries.navigation.internal.di.ak) aVar).d();
                return;
            }
        }
        q qVar = (q) this.f26733b;
        com.google.android.libraries.navigation.internal.di.l lVar = (com.google.android.libraries.navigation.internal.di.l) aVar;
        synchronized (qVar) {
            try {
                qVar.f25546b = (com.google.android.libraries.navigation.internal.di.k) lVar.d();
                bVarC = qVar.c();
                byVar = null;
                if (bVarC != null) {
                    by byVar2 = qVar.f25545a;
                    qVar.f25545a = null;
                    byVar = byVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (byVar != null) {
            byVar.d(bVarC);
        }
    }
}
