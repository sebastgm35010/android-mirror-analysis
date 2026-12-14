package com.google.android.libraries.navigation.internal.p;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30947d;

    public a(int i7, int i8, int i9, int i10) {
        this.f30944a = i7;
        this.f30945b = i8;
        this.f30946c = i9;
        this.f30947d = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.p.c
    public final int a() {
        return this.f30947d;
    }

    @Override // com.google.android.libraries.navigation.internal.p.c
    public final int b() {
        return this.f30944a;
    }

    @Override // com.google.android.libraries.navigation.internal.p.c
    public final int c() {
        return this.f30946c;
    }

    @Override // com.google.android.libraries.navigation.internal.p.c
    public final int d() {
        return this.f30945b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f30944a == cVar.b() && this.f30945b == cVar.d() && this.f30946c == cVar.c() && this.f30947d == cVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f30944a ^ 1000003) * 1000003) ^ this.f30945b) * 1000003) ^ this.f30946c) * 1000003) ^ this.f30947d;
    }

    public final String toString() {
        return "{" + this.f30944a + SearchAddress.SEPARATOR + this.f30945b + SearchAddress.SEPARATOR + this.f30946c + SearchAddress.SEPARATOR + this.f30947d + "}";
    }
}
