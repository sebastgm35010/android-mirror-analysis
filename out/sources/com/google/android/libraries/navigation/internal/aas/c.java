package com.google.android.libraries.navigation.internal.aas;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f8276f = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8281e;

    public c(float f7, float f8, float f9, float f10) {
        s.i(f7, "nx cannot be NaN");
        this.f8277a = f7;
        s.i(f8, "ny cannot be NaN");
        this.f8278b = f8;
        s.i(f9, "nz cannot be NaN");
        this.f8279c = f9;
        s.i(f10, "dotProduct cannot be NaN");
        this.f8280d = f10;
        s.a((f7 == 0.0f && f8 == 0.0f && f9 == 0.0f) ? false : true, "Zero plane illegal.");
        this.f8281e = Math.abs(f9) >= 0.9f;
    }

    @Nullable
    public final Float a(float f7, float f8, float f9) {
        String str = f8276f;
        p.f(str, 2);
        float f10 = this.f8279c;
        float f11 = (f7 * this.f8277a) + (f8 * this.f8278b) + (f9 * f10);
        if (!Float.isNaN(f11) && f11 != 0.0f) {
            return Float.valueOf(this.f8280d / f11);
        }
        p.f(str, 5);
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return r.a(Float.valueOf(this.f8277a), Float.valueOf(cVar.f8277a)) && r.a(Float.valueOf(this.f8278b), Float.valueOf(cVar.f8278b)) && r.a(Float.valueOf(this.f8279c), Float.valueOf(cVar.f8279c)) && r.a(Float.valueOf(this.f8280d), Float.valueOf(cVar.f8280d));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8277a), Float.valueOf(this.f8278b), Float.valueOf(this.f8279c), Float.valueOf(this.f8280d)});
    }

    public final String toString() {
        return aj.f(this).b("nx", this.f8277a).b("ny", this.f8278b).b("nz", this.f8279c).b("dotProduct", this.f8280d).e("isGroundPlane", this.f8281e).toString();
    }
}
