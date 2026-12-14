package com.google.android.libraries.navigation.internal.z;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.e;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.k;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mp.r;
import com.google.android.libraries.navigation.internal.mp.w;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class d {
    @SafeVarargs
    public static g a(dd ddVar, dd ddVar2, dd ddVar3, m... mVarArr) {
        g gVarB = com.google.android.libraries.navigation.internal.x.a.b(ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.w.c.dialog_negative_button)), e(ddVar, ddVar2, ddVar3));
        gVarB.e(mVarArr);
        return gVarB;
    }

    @SafeVarargs
    public static g b(dd ddVar, dd ddVar2, dd ddVar3, m... mVarArr) {
        g gVarA = com.google.android.libraries.navigation.internal.x.a.a(ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.w.c.dialog_positive_button)), e(ddVar, ddVar2, ddVar3));
        gVarA.e(mVarArr);
        return gVarA;
    }

    @SafeVarargs
    public static g c(g gVar, m... mVarArr) {
        w wVarAn = ah.an(0);
        k kVarD = d();
        gVar.e(ah.P(17));
        e eVar = new e(FrameLayout.class, wVarAn, kVarD, gVar);
        eVar.e(mVarArr);
        return eVar;
    }

    public static k d() {
        return new k(new m[]{ah.ae(-1), ah.S(-2), ch.e(com.google.android.libraries.navigation.internal.mk.e.WEIGHT_SUM, Float.valueOf(1.0f)), ah.P(1), ah.H(1), new k(new m[]{ch.e(com.google.android.libraries.navigation.internal.mk.e.LAYOUT_MARGIN_LEFT, com.google.android.libraries.navigation.internal.y.c.b()), ch.e(com.google.android.libraries.navigation.internal.mk.e.LAYOUT_MARGIN_RIGHT, com.google.android.libraries.navigation.internal.y.c.b())}), ah.U(com.google.android.libraries.navigation.internal.mu.a.g(14))});
    }

    private static k e(dd ddVar, dd ddVar2, dd ddVar3) {
        return new k(new m[]{new r(ddVar3, ah.ae(-2), ah.ae(-1)), new r(ddVar3, ah.ab(Float.valueOf(0.0f)), ah.ab(Float.valueOf(0.5f))), ah.F(new cg(ddVar)), ah.aJ(ddVar), com.google.android.libraries.navigation.internal.ah.b.b(ddVar2), ah.av(com.google.android.libraries.navigation.internal.y.c.b()), ah.at(com.google.android.libraries.navigation.internal.y.c.b()), ah.ah(1), ah.A(TextUtils.TruncateAt.END)});
    }
}
