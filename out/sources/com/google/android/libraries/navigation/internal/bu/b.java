package com.google.android.libraries.navigation.internal.bu;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21239b;

    public b(int i7, int i8) {
        this.f21238a = i7;
        this.f21239b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.bu.e
    public final int a() {
        return this.f21238a;
    }

    @Override // com.google.android.libraries.navigation.internal.bu.e
    public final int b() {
        return this.f21239b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f21238a == eVar.a() && this.f21239b == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f21238a ^ 1000003) * 1000003) ^ this.f21239b;
    }

    public final String toString() {
        return "{" + this.f21238a + SearchAddress.SEPARATOR + this.f21239b + "}";
    }
}
