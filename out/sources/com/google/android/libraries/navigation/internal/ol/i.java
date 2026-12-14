package com.google.android.libraries.navigation.internal.ol;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f30081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f30082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f30083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f30084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f30085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f30086f;

    public i(g gVar, float f7, float f8, float f9, e eVar, h hVar) {
        this.f30081a = gVar;
        this.f30083c = f7;
        this.f30084d = f8;
        this.f30085e = f9;
        this.f30086f = eVar;
        this.f30082b = hVar;
    }

    public final d a(r rVar, float f7) {
        h hVar = this.f30082b;
        float f8 = this.f30085e;
        if (hVar == h.LOCATION_AND_BEARING) {
            f8 += f7;
        }
        a aVar = new a();
        aVar.d(rVar);
        aVar.f30041c = this.f30083c;
        aVar.f30042d = this.f30084d;
        aVar.f30043e = f8;
        aVar.f30044f = this.f30086f;
        return aVar.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f30081a == iVar.f30081a && this.f30083c == iVar.f30083c && this.f30084d == iVar.f30084d && this.f30085e == iVar.f30085e && this.f30086f.equals(iVar.f30086f) && this.f30082b == iVar.f30082b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f30081a, Float.valueOf(this.f30083c), Float.valueOf(this.f30084d), Float.valueOf(this.f30085e), this.f30086f, this.f30082b});
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("id", this.f30081a);
        ak akVarB2 = akVarB.b("zoom", this.f30083c).b("tilt", this.f30084d).b("bearing", this.f30085e);
        akVarB2.g("lookAhead", this.f30086f);
        akVarB2.g("relativeTo", this.f30082b);
        return akVarB2.toString();
    }
}
