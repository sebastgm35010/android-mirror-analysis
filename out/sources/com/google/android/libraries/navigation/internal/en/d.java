package com.google.android.libraries.navigation.internal.en;

import com.google.android.libraries.navigation.internal.ya.an;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final an f24031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f24033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final an f24034g;

    public d(String str, int i7, int i8, an anVar, boolean z6, boolean z7, an anVar2) {
        this.f24028a = str;
        this.f24029b = i7;
        this.f24030c = i8;
        this.f24031d = anVar;
        this.f24032e = z6;
        this.f24033f = z7;
        this.f24034g = anVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final int a() {
        return this.f24029b;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final int b() {
        return this.f24030c;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final an c() {
        return this.f24031d;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final an d() {
        return this.f24034g;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final String e() {
        return this.f24028a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f24028a.equals(pVar.e()) && this.f24029b == pVar.a() && this.f24030c == pVar.b() && this.f24031d.equals(pVar.c()) && this.f24032e == pVar.g() && this.f24033f == pVar.f() && this.f24034g.equals(pVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final boolean f() {
        return this.f24033f;
    }

    @Override // com.google.android.libraries.navigation.internal.en.p
    public final boolean g() {
        return this.f24032e;
    }

    public final int hashCode() {
        return ((((((((((((this.f24028a.hashCode() ^ 1000003) * 1000003) ^ this.f24029b) * 1000003) ^ this.f24030c) * 1000003) ^ this.f24031d.hashCode()) * 1000003) ^ (true != this.f24032e ? 1237 : 1231)) * 1000003) ^ (true != this.f24033f ? 1237 : 1231)) * 1000003) ^ this.f24034g.hashCode();
    }

    public final String toString() {
        an anVar = this.f24034g;
        return "{" + this.f24028a + SearchAddress.SEPARATOR + this.f24029b + SearchAddress.SEPARATOR + this.f24030c + SearchAddress.SEPARATOR + String.valueOf(this.f24031d) + SearchAddress.SEPARATOR + this.f24032e + SearchAddress.SEPARATOR + this.f24033f + SearchAddress.SEPARATOR + String.valueOf(anVar) + "}";
    }
}
