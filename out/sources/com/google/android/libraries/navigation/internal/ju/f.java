package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.ys.ce;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f26969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ce f26970b;

    public f(er erVar, ce ceVar) {
        this.f26969a = erVar;
        this.f26970b = ceVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.t
    public final er a() {
        return this.f26969a;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.t
    public final ce b() {
        return this.f26970b;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.t
    public final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (ht.i(this.f26969a, tVar.a()) && this.f26970b.equals(tVar.b())) {
                tVar.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f26969a.hashCode() ^ 1000003) * 1000003) ^ this.f26970b.hashCode()) * 1000003;
    }

    public final String toString() {
        ce ceVar = this.f26970b;
        return "{" + String.valueOf(this.f26969a) + SearchAddress.SEPARATOR + String.valueOf(ceVar) + SearchAddress.SEPARATOR + ((String) null) + "}";
    }
}
