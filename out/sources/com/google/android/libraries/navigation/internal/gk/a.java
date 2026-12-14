package com.google.android.libraries.navigation.internal.gk;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cz f25021b;

    public a(String str, cz czVar) {
        Objects.requireNonNull(str);
        this.f25020a = str;
        Objects.requireNonNull(czVar);
        this.f25021b = czVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.c
    public final cz a() {
        return this.f25021b;
    }

    @Override // com.google.android.libraries.navigation.internal.gk.c
    public final String b() {
        return this.f25020a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f25020a.equals(cVar.b()) && this.f25021b.equals(cVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25020a.hashCode() ^ 1000003) * 1000003) ^ this.f25021b.hashCode();
    }

    public final String toString() {
        return "{" + this.f25020a + SearchAddress.SEPARATOR + String.valueOf(this.f25021b) + "}";
    }
}
