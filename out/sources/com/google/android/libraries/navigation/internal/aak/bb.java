package com.google.android.libraries.navigation.internal.aak;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aaf.ee;
import com.google.android.libraries.navigation.internal.aaf.fj;
import com.google.android.libraries.navigation.internal.aaf.fy;

/* JADX INFO: loaded from: classes4.dex */
public class bb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bb f7303c = new bb();

    protected bb() {
    }

    @NonNull
    public com.google.android.libraries.navigation.internal.oe.k a(com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.m mVar, fy fyVar) {
        return am.a(beVar, mVar, fyVar);
    }

    @NonNull
    public com.google.android.libraries.navigation.internal.aaf.bq b(Context context, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.no.i iVar, float f7) {
        return new com.google.android.libraries.navigation.internal.aaf.br(context, aVar, eVar, acVar, iVar, f7);
    }

    @NonNull
    public ee e(@NonNull com.google.android.libraries.navigation.internal.oe.k kVar, @NonNull com.google.android.libraries.navigation.internal.aal.as asVar, String str, @Nullable Integer num, boolean z6, boolean z7, @Nullable com.google.android.libraries.navigation.internal.vg.e eVar, com.google.android.libraries.navigation.internal.aaf.be beVar) {
        bd bdVarB = am.b();
        if (bdVarB == null) {
            return new ap(new com.google.android.libraries.navigation.internal.oe.j(kVar, asVar, (com.google.android.libraries.navigation.internal.rk.l) kVar.b().f(), str, num, z6, z7, eVar));
        }
        l lVar = new l(((o) bdVarB).f7599a);
        lVar.f7580b = asVar;
        lVar.f7581c = str;
        lVar.f7582d = num;
        lVar.f7583e = Boolean.valueOf(z6);
        lVar.f7584f = Boolean.valueOf(z7);
        com.google.android.libraries.navigation.internal.ael.j.a(lVar.f7580b, com.google.android.libraries.navigation.internal.ov.j.class);
        com.google.android.libraries.navigation.internal.ael.j.a(lVar.f7581c, String.class);
        com.google.android.libraries.navigation.internal.ael.j.a(lVar.f7583e, Boolean.class);
        com.google.android.libraries.navigation.internal.ael.j.a(lVar.f7584f, Boolean.class);
        return new m(lVar.f7579a, lVar.f7580b, lVar.f7581c, lVar.f7582d, lVar.f7583e, lVar.f7584f);
    }

    @NonNull
    public fj g(com.google.android.libraries.navigation.internal.nu.y yVar, com.google.android.libraries.navigation.internal.aaf.be beVar, al alVar, com.google.android.libraries.navigation.internal.nw.h hVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.np.f fVar, com.google.android.libraries.navigation.internal.oq.s sVar) {
        return new cw(yVar, beVar, alVar, hVar);
    }
}
