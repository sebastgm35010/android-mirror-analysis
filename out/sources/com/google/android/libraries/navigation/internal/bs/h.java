package com.google.android.libraries.navigation.internal.bs;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21112d;

    public h(int i7, int i8, int i9, int i10) {
        this.f21109a = i7;
        this.f21110b = i8;
        this.f21111c = i9;
        this.f21112d = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.c
    public final int a() {
        return this.f21111c;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.c
    public final int b() {
        return this.f21112d;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.c
    public final int c() {
        return this.f21109a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.c
    public final int d() {
        return this.f21110b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f21109a == cVar.c() && this.f21110b == cVar.d() && this.f21111c == cVar.a() && this.f21112d == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f21109a ^ 1000003) * 1000003) ^ this.f21110b) * 1000003) ^ this.f21111c) * 1000003) ^ this.f21112d;
    }

    public final String toString() {
        return "{" + this.f21109a + SearchAddress.SEPARATOR + this.f21110b + SearchAddress.SEPARATOR + this.f21111c + SearchAddress.SEPARATOR + this.f21112d + "}";
    }
}
