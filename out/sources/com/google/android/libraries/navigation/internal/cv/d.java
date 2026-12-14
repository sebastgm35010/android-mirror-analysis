package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f22155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f22156b;

    public d(er erVar, er erVar2) {
        this.f22156b = erVar;
        this.f22155a = erVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.p
    public final er a() {
        return this.f22155a;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.p
    public final er b() {
        return this.f22156b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (ht.i(this.f22156b, pVar.b()) && ht.i(this.f22155a, pVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22156b.hashCode() ^ 1000003) * 1000003) ^ this.f22155a.hashCode();
    }

    public final String toString() {
        er erVar = this.f22155a;
        return "{" + String.valueOf(this.f22156b) + SearchAddress.SEPARATOR + String.valueOf(erVar) + "}";
    }
}
