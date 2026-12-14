package com.google.android.libraries.navigation.internal.ea;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class a extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23476b;

    public a(int i7, boolean z6) {
        this.f23475a = i7;
        this.f23476b = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.w
    public final int a() {
        return this.f23475a;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.w
    public final boolean b() {
        return this.f23476b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f23475a == wVar.a() && this.f23476b == wVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f23476b ? 1237 : 1231) ^ ((this.f23475a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "{" + this.f23475a + SearchAddress.SEPARATOR + this.f23476b + "}";
    }
}
