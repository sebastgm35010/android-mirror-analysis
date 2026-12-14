package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lc f27041a;

    public o(lc lcVar, long j7, long j8) {
        super(j7, j8);
        this.f27041a = lcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            if (lbVar.f15116a.G()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            lbVar.f15117b = lbVar.u();
            lbVar.z(this.f27041a);
            if ((this.f27041a.f17491b & 128) != 0) {
                long j7 = this.f27013b;
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar = (lc) lbVar.f15117b;
                lcVar.f17491b |= 1;
                lcVar.f17493d = j7;
                au auVar = this.f27041a.f17500k;
                if (auVar == null) {
                    auVar = au.f41011a;
                }
                at atVar = (at) au.f41011a.r(auVar);
                long j8 = this.f27013b;
                long j9 = this.f27014c;
                if (!atVar.f15117b.G()) {
                    atVar.x();
                }
                long j10 = j8 - j9;
                au auVar2 = (au) atVar.f15117b;
                auVar2.f41013b |= 128;
                auVar2.f41018g = j10;
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar2 = (lc) lbVar.f15117b;
                au auVar3 = (au) atVar.v();
                auVar3.getClass();
                lcVar2.f17500k = auVar3;
                lcVar2.f17491b |= 128;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
