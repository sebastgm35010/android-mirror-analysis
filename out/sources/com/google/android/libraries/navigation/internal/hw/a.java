package com.google.android.libraries.navigation.internal.hw;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f26071c;

    public a(h hVar, int i7, double d7) {
        Objects.requireNonNull(hVar);
        this.f26069a = hVar;
        this.f26070b = i7;
        this.f26071c = d7;
    }

    @Override // com.google.android.libraries.navigation.internal.hw.i
    public final double a() {
        return this.f26071c;
    }

    @Override // com.google.android.libraries.navigation.internal.hw.i
    public final int b() {
        return this.f26070b;
    }

    @Override // com.google.android.libraries.navigation.internal.hw.i
    public final h c() {
        return this.f26069a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f26069a.equals(iVar.c()) && this.f26070b == iVar.b() && Double.doubleToLongBits(this.f26071c) == Double.doubleToLongBits(iVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f26069a.hashCode() ^ 1000003;
        double d7 = this.f26071c;
        return (((iHashCode * 1000003) ^ this.f26070b) * 1000003) ^ ((int) (Double.doubleToLongBits(d7) ^ (Double.doubleToLongBits(d7) >>> 32)));
    }

    public final String toString() {
        return "{" + String.valueOf(this.f26069a) + SearchAddress.SEPARATOR + this.f26070b + SearchAddress.SEPARATOR + this.f26071c + "}";
    }
}
