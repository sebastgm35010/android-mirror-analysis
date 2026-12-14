package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acv.ad;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.yu.aa;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.z;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27024a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ad f27026e;

    public e(com.google.android.libraries.navigation.internal.mb.b bVar, int i7, int i8, ad adVar) {
        super(bVar.c());
        this.f27024a = i7;
        this.f27025d = i8;
        this.f27026e = adVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            z zVar = (z) aa.f40942a.q();
            if (!zVar.f15117b.G()) {
                zVar.x();
            }
            int i7 = this.f27024a;
            bi biVar = zVar.f15117b;
            aa aaVar = (aa) biVar;
            aaVar.f40944b |= 2;
            aaVar.f40945c = i7;
            int i8 = this.f27025d;
            if (!biVar.G()) {
                zVar.x();
            }
            bi biVar2 = zVar.f15117b;
            aa aaVar2 = (aa) biVar2;
            aaVar2.f40944b |= 4;
            aaVar2.f40946d = i8;
            ad adVar = this.f27026e;
            if (!biVar2.G()) {
                zVar.x();
            }
            aa aaVar3 = (aa) zVar.f15117b;
            aaVar3.f40947e = adVar.f14751e;
            aaVar3.f40944b |= 8;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            aa aaVar4 = (aa) zVar.v();
            au auVar2 = au.f41011a;
            aaVar4.getClass();
            auVar.f41024m = aaVar4;
            auVar.f41013b |= 16384;
        } catch (Throwable th) {
            throw th;
        }
    }
}
