package com.google.android.libraries.navigation.internal.jy;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.fz.h f27235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f27236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f27237c;

    public b(com.google.android.libraries.navigation.internal.fz.h hVar, er erVar, y yVar) {
        Objects.requireNonNull(hVar);
        this.f27235a = hVar;
        Objects.requireNonNull(erVar);
        this.f27236b = erVar;
        Objects.requireNonNull(yVar);
        this.f27237c = yVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.o
    public final com.google.android.libraries.navigation.internal.fz.h a() {
        return this.f27235a;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.o
    public final y b() {
        return this.f27237c;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.o
    public final er c() {
        return this.f27236b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f27235a.equals(oVar.a()) && ht.i(this.f27236b, oVar.c()) && this.f27237c.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f27235a.hashCode() ^ 1000003) * 1000003) ^ this.f27236b.hashCode()) * 1000003) ^ this.f27237c.hashCode();
    }

    public final String toString() {
        y yVar = this.f27237c;
        er erVar = this.f27236b;
        return "{" + String.valueOf(this.f27235a) + SearchAddress.SEPARATOR + String.valueOf(erVar) + SearchAddress.SEPARATOR + String.valueOf(yVar) + "}";
    }
}
