package com.google.android.libraries.navigation.internal.pp;

import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.aq;
import com.google.android.libraries.navigation.internal.ps.ba;
import com.google.android.libraries.navigation.internal.ps.bb;
import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ps.bp;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bp f32296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bp f32297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bb f32298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public aq f32299d;

    public final ai a(ba baVar, int i7) {
        return b(baVar, i7, fc.f19260a);
    }

    public final ai b(ba baVar, int i7, ey eyVar) {
        if (baVar.f()) {
            return ai.f32375c;
        }
        if (!baVar.e()) {
            bn bnVarC = baVar.c(this.f32296a);
            aq aqVar = this.f32299d;
            bn bnVarJ = aqVar != null ? bnVarC.j(aqVar.B) : null;
            return bnVarJ != null ? bnVarJ.f(i7) : bnVarC.f(i7);
        }
        bp bpVar = this.f32297b;
        bb bbVar = this.f32298c;
        if (bpVar == null) {
            return ai.f32375c;
        }
        int i8 = baVar.f32496e;
        if (i8 != 0) {
            return bpVar.b(i8).e(i7);
        }
        long j7 = baVar.f32494c;
        if (j7 != -1) {
            return bpVar.c(ba.a(j7, bbVar, eyVar)).f(i7);
        }
        int i9 = baVar.f32495d;
        return i9 != -1 ? bpVar.c(i9).f(i7) : ai.f32375c;
    }

    public final bn c(ba baVar) {
        return d(baVar, fc.f19260a);
    }

    public final bn d(ba baVar, ey eyVar) {
        if (baVar.f()) {
            return bn.f32553a;
        }
        if (baVar.e()) {
            return baVar.d(this.f32297b, this.f32298c, eyVar);
        }
        bn bnVarC = baVar.c(this.f32296a);
        aq aqVar = this.f32299d;
        bn bnVarJ = aqVar != null ? bnVarC.j(aqVar.B) : null;
        return bnVarJ != null ? bnVarJ : bnVarC;
    }

    public final ai e(bl blVar) {
        return b(blVar.l(), blVar.k(), fc.f19260a);
    }

    public final ai f(bl blVar, ey eyVar) {
        return b(blVar.l(), blVar.k(), eyVar);
    }
}
