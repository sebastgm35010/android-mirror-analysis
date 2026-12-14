package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f22193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er f22195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f22196d;

    public l(Long l6, boolean z6, er erVar, p pVar) {
        this.f22193a = l6;
        this.f22194b = z6;
        this.f22195c = erVar;
        this.f22196d = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.y
    public final p a() {
        return this.f22196d;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.y
    public final er b() {
        return this.f22195c;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.y
    public final Long c() {
        return this.f22193a;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.y
    public final boolean d() {
        return this.f22194b;
    }

    public final boolean equals(Object obj) {
        p pVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f22193a.equals(yVar.c()) && this.f22194b == yVar.d() && ht.i(this.f22195c, yVar.b()) && ((pVar = this.f22196d) != null ? pVar.equals(yVar.a()) : yVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f22193a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f22194b ? 1237 : 1231)) * 1000003) ^ this.f22195c.hashCode();
        p pVar = this.f22196d;
        return (iHashCode * 1000003) ^ (pVar == null ? 0 : pVar.hashCode());
    }

    public final String toString() {
        p pVar = this.f22196d;
        return "{" + this.f22193a + SearchAddress.SEPARATOR + this.f22194b + SearchAddress.SEPARATOR + String.valueOf(this.f22195c) + SearchAddress.SEPARATOR + String.valueOf(pVar) + "}";
    }
}
