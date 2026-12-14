package com.google.android.libraries.navigation.internal.jy;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jv.c f27227b;

    public a(String str, com.google.android.libraries.navigation.internal.jv.c cVar) {
        Objects.requireNonNull(str);
        this.f27226a = str;
        Objects.requireNonNull(cVar);
        this.f27227b = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.h
    public final com.google.android.libraries.navigation.internal.jv.c a() {
        return this.f27227b;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.h
    public final String b() {
        return this.f27226a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f27226a.equals(hVar.b()) && this.f27227b.equals(hVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f27226a.hashCode() ^ 1000003) * 1000003) ^ this.f27227b.hashCode();
    }

    public final String toString() {
        return "{" + this.f27226a + SearchAddress.SEPARATOR + String.valueOf(this.f27227b) + "}";
    }
}
