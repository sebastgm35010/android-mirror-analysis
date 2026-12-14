package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ya.an;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.js.c f26962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f26963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final an f26964c;

    public c(com.google.android.libraries.navigation.internal.js.c cVar, q qVar, an anVar) {
        Objects.requireNonNull(cVar);
        this.f26962a = cVar;
        Objects.requireNonNull(qVar);
        this.f26963b = qVar;
        Objects.requireNonNull(anVar);
        this.f26964c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.r
    public final com.google.android.libraries.navigation.internal.js.c a() {
        return this.f26962a;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.r
    public final q b() {
        return this.f26963b;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.r
    public final an c() {
        return this.f26964c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f26962a.equals(rVar.a()) && this.f26963b.equals(rVar.b()) && this.f26964c.equals(rVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f26962a.hashCode() ^ 1000003) * 1000003) ^ this.f26963b.hashCode()) * 1000003) ^ this.f26964c.hashCode();
    }

    public final String toString() {
        an anVar = this.f26964c;
        q qVar = this.f26963b;
        return "{" + String.valueOf(this.f26962a) + SearchAddress.SEPARATOR + qVar.toString() + SearchAddress.SEPARATOR + anVar.toString() + "}";
    }
}
