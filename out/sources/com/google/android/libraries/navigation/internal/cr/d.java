package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bb f21803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acv.al f21804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f21805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21806d;

    public d(bb bbVar, com.google.android.libraries.navigation.internal.acv.al alVar, er erVar, boolean z6) {
        Objects.requireNonNull(bbVar);
        this.f21803a = bbVar;
        Objects.requireNonNull(alVar);
        this.f21804b = alVar;
        Objects.requireNonNull(erVar);
        this.f21805c = erVar;
        this.f21806d = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ay
    public final bb a() {
        return this.f21803a;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ay
    public final er b() {
        return this.f21805c;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ay
    public final com.google.android.libraries.navigation.internal.acv.al c() {
        return this.f21804b;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ay
    public final boolean d() {
        return this.f21806d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ay) {
            ay ayVar = (ay) obj;
            if (this.f21803a.equals(ayVar.a()) && this.f21804b.equals(ayVar.c()) && ht.i(this.f21805c, ayVar.b()) && this.f21806d == ayVar.d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f21803a.hashCode() ^ 1000003) * 1000003) ^ this.f21804b.hashCode()) * 1000003) ^ this.f21805c.hashCode()) * 1000003) ^ (true != this.f21806d ? 1237 : 1231);
    }

    public final String toString() {
        er erVar = this.f21805c;
        com.google.android.libraries.navigation.internal.acv.al alVar = this.f21804b;
        return "{" + this.f21803a.toString() + SearchAddress.SEPARATOR + String.valueOf(alVar) + SearchAddress.SEPARATOR + String.valueOf(erVar) + SearchAddress.SEPARATOR + this.f21806d + "}";
    }
}
