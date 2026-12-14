package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21122a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final er f21123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acv.al f21124e;

    public l(er erVar, int i7, com.google.android.libraries.navigation.internal.acv.al alVar) {
        Objects.requireNonNull(erVar);
        this.f21123d = erVar;
        this.f21122a = i7;
        this.f21124e = alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.be
    public final int a() {
        return this.f21122a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.be
    public final er b() {
        return this.f21123d;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.be
    public final com.google.android.libraries.navigation.internal.acv.al c() {
        return this.f21124e;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.acv.al alVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof be) {
            be beVar = (be) obj;
            if (ht.i(this.f21123d, beVar.b()) && this.f21122a == beVar.a() && ((alVar = this.f21124e) != null ? alVar.equals(beVar.c()) : beVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21123d.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.acv.al alVar = this.f21124e;
        return (((iHashCode * 1000003) ^ this.f21122a) * 1000003) ^ (alVar == null ? 0 : alVar.hashCode());
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.acv.al alVar = this.f21124e;
        return "{" + String.valueOf(this.f21123d) + SearchAddress.SEPARATOR + this.f21122a + SearchAddress.SEPARATOR + String.valueOf(alVar) + "}";
    }
}
