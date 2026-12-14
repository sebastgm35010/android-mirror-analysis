package com.google.android.libraries.navigation.internal.pi;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f31899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f31900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f31901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f31902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bg f31903e = new bg();

    public a() {
    }

    public final float a() {
        return this.f31902d - this.f31900b;
    }

    public final float b() {
        return this.f31901c - this.f31899a;
    }

    public final b c() {
        b bVar = new b();
        float f7 = this.f31899a;
        float f8 = this.f31901c;
        float f9 = this.f31900b;
        float f10 = this.f31902d;
        bVar.g((f7 + f8) * 0.5f, (f9 + f10) * 0.5f, 0.0d, (f8 - f7) * 0.5f, (f10 - f9) * 0.5f);
        return bVar;
    }

    public final void d(int i7, bg bgVar) {
        bgVar.p((i7 == 0 || i7 == 3) ? this.f31901c : this.f31899a, i7 < 2 ? this.f31902d : this.f31900b);
    }

    public final void e(float f7, float f8, float f9, float f10) {
        this.f31899a = f7;
        this.f31900b = f8;
        this.f31901c = f9;
        this.f31902d = f10;
        this.f31903e.p((f7 + f9) * 0.5f, (f8 + f10) * 0.5f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f31899a == aVar.f31899a && this.f31901c == aVar.f31901c && this.f31900b == aVar.f31900b && this.f31902d == aVar.f31902d) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(bg bgVar) {
        float f7 = bgVar.f3713b;
        float f8 = bgVar.f3714c;
        return this.f31899a <= f7 && f7 <= this.f31901c && this.f31900b <= f8 && f8 <= this.f31902d;
    }

    public final boolean g(a aVar) {
        return this.f31899a <= aVar.f31901c && this.f31900b <= aVar.f31902d && this.f31901c >= aVar.f31899a && this.f31902d >= aVar.f31900b;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f31899a) + 31) * 31) + Float.floatToIntBits(this.f31900b)) * 31) + Float.floatToIntBits(this.f31901c)) * 31) + Float.floatToIntBits(this.f31902d);
    }

    public final String toString() {
        return "AABB[[" + this.f31899a + SearchAddress.SEPARATOR + this.f31900b + "], [" + this.f31901c + SearchAddress.SEPARATOR + this.f31902d + "]]";
    }

    public a(float f7, float f8, float f9, float f10) {
        e(f7, f8, f9, f10);
    }
}
