package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.yu.af;
import com.google.android.libraries.navigation.internal.yu.ag;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26990a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26991b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f26992c = 0.0f;

    public final ag a() {
        af afVar = (af) ag.f40962a.q();
        int i7 = this.f26990a;
        if (!afVar.f15117b.G()) {
            afVar.x();
        }
        bi biVar = afVar.f15117b;
        ag agVar = (ag) biVar;
        agVar.f40964b |= 1;
        agVar.f40965c = i7;
        float f7 = this.f26991b;
        if (!biVar.G()) {
            afVar.x();
        }
        bi biVar2 = afVar.f15117b;
        ag agVar2 = (ag) biVar2;
        agVar2.f40964b |= 2;
        agVar2.f40966d = f7;
        float f8 = this.f26992c;
        if (!biVar2.G()) {
            afVar.x();
        }
        ag agVar3 = (ag) afVar.f15117b;
        agVar3.f40964b |= 4;
        agVar3.f40967e = f8;
        return (ag) afVar.v();
    }

    public final void b(float f7) {
        this.f26990a++;
        this.f26991b += f7;
        this.f26992c += f7 * f7;
    }

    public final String toString() {
        int i7 = this.f26990a;
        float fSqrt = 0.0f;
        float f7 = i7 == 0 ? 0.0f : this.f26991b / i7;
        if (i7 != 0) {
            float f8 = i7 * this.f26992c;
            float f9 = this.f26991b;
            fSqrt = (float) (Math.sqrt(f8 - (f9 * f9)) / ((double) i7));
        }
        return new ak("FLOAT_STATISTICS_TRACKER").c("N", this.f26990a).b("SUM", this.f26991b).b("SUM_SQUARES", this.f26992c).b("AVG", f7).b("DEV", fSqrt).toString();
    }
}
