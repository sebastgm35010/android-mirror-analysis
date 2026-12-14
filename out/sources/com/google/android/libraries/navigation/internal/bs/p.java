package com.google.android.libraries.navigation.internal.bs;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class p extends cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.r f21139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21141c;

    public p(com.google.android.libraries.geo.mapcore.api.model.r rVar, int i7, int i8) {
        Objects.requireNonNull(rVar);
        this.f21139a = rVar;
        this.f21140b = i7;
        this.f21141c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cc
    public final int a() {
        return this.f21140b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cc
    public final int b() {
        return this.f21141c;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.cc
    public final com.google.android.libraries.geo.mapcore.api.model.r c() {
        return this.f21139a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc) {
            cc ccVar = (cc) obj;
            if (this.f21139a.equals(ccVar.c()) && this.f21140b == ccVar.a() && this.f21141c == ccVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f21139a.hashCode() ^ 1000003) * 1000003) ^ this.f21140b) * 1000003) ^ this.f21141c;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f21139a) + SearchAddress.SEPARATOR + this.f21140b + SearchAddress.SEPARATOR + this.f21141c + "}";
    }
}
