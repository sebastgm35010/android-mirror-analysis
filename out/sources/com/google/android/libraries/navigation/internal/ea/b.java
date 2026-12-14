package com.google.android.libraries.navigation.internal.ea;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23532b;

    public b(int i7, int i8) {
        this.f23531a = i7;
        this.f23532b = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.y
    public final int a() {
        return this.f23531a;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.y
    public final int b() {
        return this.f23532b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f23531a == yVar.a() && this.f23532b == yVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f23531a ^ 1000003) * 1000003) ^ this.f23532b;
    }

    public final String toString() {
        return "{" + this.f23531a + SearchAddress.SEPARATOR + this.f23532b + "}";
    }
}
