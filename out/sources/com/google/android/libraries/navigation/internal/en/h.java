package com.google.android.libraries.navigation.internal.en;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f24045b;

    public h(int i7, q qVar) {
        this.f24044a = i7;
        this.f24045b = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.en.w
    public final int a() {
        return this.f24044a;
    }

    @Override // com.google.android.libraries.navigation.internal.en.w
    public final q b() {
        return this.f24045b;
    }

    @Override // com.google.android.libraries.navigation.internal.en.w
    public final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f24044a == wVar.a() && this.f24045b.equals(wVar.b())) {
                wVar.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f24044a ^ 1000003) * 1000003) ^ this.f24045b.hashCode()) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "{" + this.f24044a + SearchAddress.SEPARATOR + String.valueOf(this.f24045b) + SearchAddress.SEPARATOR + "false}";
    }
}
