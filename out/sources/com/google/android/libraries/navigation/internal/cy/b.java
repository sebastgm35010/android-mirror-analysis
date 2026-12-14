package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f22285b;

    public b(int i7, er erVar) {
        this.f22284a = i7;
        this.f22285b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.o
    public final int a() {
        return this.f22284a;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.o
    public final er b() {
        return this.f22285b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f22284a == oVar.a() && ht.i(this.f22285b, oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22284a ^ 1000003) * 1000003) ^ this.f22285b.hashCode();
    }

    public final String toString() {
        return "{" + this.f22284a + SearchAddress.SEPARATOR + String.valueOf(this.f22285b) + "}";
    }
}
