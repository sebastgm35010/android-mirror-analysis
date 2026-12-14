package com.google.android.libraries.navigation.internal.th;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36567e;

    public i(int i7, Class cls, h hVar, ap apVar) {
        super(cls, hVar, apVar);
        this.f36567e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f36567e != 0) {
            h hVar = (h) this.f26733b;
            if (hVar.f36563v) {
                hVar.p();
                return;
            }
            return;
        }
        h hVar2 = (h) this.f26733b;
        if (((com.google.android.libraries.navigation.internal.eb.a) aVar) != com.google.android.libraries.navigation.internal.eb.a.CANCEL || hVar2.q()) {
            return;
        }
        com.google.android.libraries.navigation.internal.dz.c cVar = hVar2.f36549h;
        ar.q(cVar);
        cVar.e(com.google.android.libraries.navigation.internal.pu.a.OFF);
    }
}
