package com.google.android.libraries.navigation.internal.n;

import com.google.android.libraries.navigation.internal.mu.ah;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ah f29168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f29169b;

    public a(ah ahVar, boolean z6) {
        this.f29168a = ahVar;
        this.f29169b = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.n.c
    protected final ah a() {
        return this.f29168a;
    }

    @Override // com.google.android.libraries.navigation.internal.n.c
    protected final boolean b() {
        return this.f29169b;
    }

    @Override // com.google.android.libraries.navigation.internal.n.c
    protected final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            ah ahVar = this.f29168a;
            if (ahVar != null ? ahVar.equals(cVar.a()) : cVar.a() == null) {
                if (this.f29169b == cVar.b()) {
                    cVar.c();
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ah ahVar = this.f29168a;
        return (((((ahVar == null ? 0 : ahVar.hashCode()) ^ 1000003) * 1000003) ^ (true != this.f29169b ? 1237 : 1231)) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "{" + String.valueOf(this.f29168a) + SearchAddress.SEPARATOR + this.f29169b + SearchAddress.SEPARATOR + "false}";
    }
}
