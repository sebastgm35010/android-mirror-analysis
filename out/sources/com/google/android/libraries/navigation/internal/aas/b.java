package com.google.android.libraries.navigation.internal.aas;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final String f8273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8275g;

    public b(@NonNull String str, float f7, float f8) {
        s.k(str, "panoId");
        this.f8273e = str;
        s.i(f7, "dXm cannot be NaN");
        this.f8274f = f7;
        s.i(f8, "dYm cannot be NaN");
        this.f8275g = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return r.a(this.f8273e, bVar.f8273e) && r.a(Float.valueOf(this.f8274f), Float.valueOf(bVar.f8274f)) && r.a(Float.valueOf(this.f8275g), Float.valueOf(bVar.f8275g));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8273e, Float.valueOf(this.f8274f), Float.valueOf(this.f8275g)});
    }

    public String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("panoId", this.f8273e);
        return ajVarF.b("dXm", this.f8274f).b("dYm", this.f8275g).toString();
    }
}
