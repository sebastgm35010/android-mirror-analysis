package com.google.android.libraries.navigation.internal.bs;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class k extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.j f21118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f21119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21121e;

    public k(String str, com.google.android.libraries.geo.mapcore.api.model.j jVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, int i7, int i8) {
        Objects.requireNonNull(str);
        this.f21117a = str;
        Objects.requireNonNull(jVar);
        this.f21118b = jVar;
        Objects.requireNonNull(zVar);
        this.f21119c = zVar;
        this.f21120d = i7;
        this.f21121e = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.am
    public final int a() {
        return this.f21120d;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.am
    public final int b() {
        return this.f21121e;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.am
    public final com.google.android.libraries.geo.mapcore.api.model.j c() {
        return this.f21118b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.am
    public final com.google.android.libraries.geo.mapcore.api.model.z d() {
        return this.f21119c;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.am
    public final String e() {
        return this.f21117a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof am) {
            am amVar = (am) obj;
            if (this.f21117a.equals(amVar.e()) && this.f21118b.equals(amVar.c()) && this.f21119c.equals(amVar.d()) && this.f21120d == amVar.a() && this.f21121e == amVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f21117a.hashCode() ^ 1000003) * 1000003) ^ this.f21118b.hashCode()) * 1000003) ^ this.f21119c.hashCode()) * 1000003) ^ this.f21120d) * 1000003) ^ this.f21121e;
    }

    public final String toString() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f21119c;
        return "{" + this.f21117a + SearchAddress.SEPARATOR + this.f21118b.f() + SearchAddress.SEPARATOR + zVar.toString() + SearchAddress.SEPARATOR + this.f21120d + SearchAddress.SEPARATOR + this.f21121e + "}";
    }
}
