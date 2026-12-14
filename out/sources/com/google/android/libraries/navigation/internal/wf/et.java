package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.TimeAndDistance;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class et implements com.google.android.libraries.navigation.internal.uu.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f38476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fg f38477b;

    public et(fg fgVar, m mVar) {
        this.f38476a = mVar;
        this.f38477b = fgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void a(com.google.android.libraries.navigation.internal.uu.c cVar) {
        this.f38476a.d(fw.f38539a);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void b(com.google.android.libraries.navigation.internal.bs.af afVar) {
        List listD = afVar.d(this.f38477b.f38493e);
        int i7 = ((com.google.android.libraries.navigation.internal.bs.bd) listD.get(0)).i();
        TimeAndDistance timeAndDistance = new TimeAndDistance(((com.google.android.libraries.navigation.internal.bs.bd) listD.get(0)).t(0.0d), i7, ((com.google.android.libraries.navigation.internal.bs.bd) listD.get(0)).I().f14168e);
        int i8 = i7;
        int i9 = 0;
        for (int i10 = 0; i10 < ((lr) listD).f40144c; i10++) {
            int i11 = ((com.google.android.libraries.navigation.internal.bs.bd) listD.get(i10)).i();
            if (i11 < i8) {
                i9 = i10;
            }
            if (i11 < i8) {
                i8 = i11;
            }
        }
        this.f38476a.d(new fw(timeAndDistance, i9 != 0 ? new TimeAndDistance(((com.google.android.libraries.navigation.internal.bs.bd) listD.get(i9)).t(0.0d), i8, ((com.google.android.libraries.navigation.internal.bs.bd) listD.get(i9)).I().f14168e) : timeAndDistance));
    }
}
