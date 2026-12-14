package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static r a(z zVar) {
        return new r(zVar.b(), zVar.d());
    }

    public static t b(bl blVar) {
        s sVar = new s();
        sVar.b(a(blVar.f3730c));
        sVar.b(a(blVar.f3729b));
        com.google.android.libraries.navigation.internal.ya.ar.l(!sVar.a(), "No points included");
        return new t(new r(sVar.f3767a, sVar.f3769c), new r(sVar.f3768b, sVar.f3770d));
    }

    public static z c(r rVar) {
        return z.A(rVar.f3765a, rVar.f3766b);
    }
}
