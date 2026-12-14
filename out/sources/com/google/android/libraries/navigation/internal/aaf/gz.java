package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import com.google.android.gms.maps.model.StampStyle;

/* JADX INFO: loaded from: classes4.dex */
public final class gz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StampStyle f6858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f6859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f6860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f6861d;

    public gz(StampStyle stampStyle, z zVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(stampStyle, "clientStampStyle");
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "bitmapManager");
        this.f6858a = stampStyle;
        this.f6860c = zVar;
        x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(stampStyle.getStamp().f3454a);
        this.f6861d = xVar;
        zVar.b(xVar);
        this.f6859b = zVar.a(xVar);
    }
}
