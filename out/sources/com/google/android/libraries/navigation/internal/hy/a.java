package com.google.android.libraries.navigation.internal.hy;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hz.b f26125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f26129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f26130f;

    public a(int i7, int i8, int i9, String str, com.google.android.libraries.navigation.internal.hz.b bVar, String str2) {
        this.f26127c = i7;
        this.f26128d = i8;
        this.f26129e = i9;
        Objects.requireNonNull(str);
        this.f26130f = str;
        Objects.requireNonNull(bVar);
        this.f26125a = bVar;
        Objects.requireNonNull(str2);
        this.f26126b = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final int a() {
        return this.f26127c;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final int b() {
        return this.f26128d;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final int c() {
        return this.f26129e;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final com.google.android.libraries.navigation.internal.hz.b d() {
        return this.f26125a;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final String e() {
        return this.f26130f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f26127c == fVar.a() && this.f26128d == fVar.b() && this.f26129e == fVar.c() && this.f26130f.equals(fVar.e()) && this.f26125a.equals(fVar.d()) && this.f26126b.equals(fVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.hy.f
    public final String f() {
        return this.f26126b;
    }

    public final int hashCode() {
        return ((((((((((this.f26127c ^ 1000003) * 1000003) ^ this.f26128d) * 1000003) ^ this.f26129e) * 1000003) ^ this.f26130f.hashCode()) * 1000003) ^ this.f26125a.hashCode()) * 1000003) ^ this.f26126b.hashCode();
    }

    public final String toString() {
        return "{" + this.f26127c + SearchAddress.SEPARATOR + this.f26128d + SearchAddress.SEPARATOR + this.f26129e + SearchAddress.SEPARATOR + this.f26130f + SearchAddress.SEPARATOR + this.f26125a.toString() + SearchAddress.SEPARATOR + this.f26126b + "}";
    }
}
