package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f22358b;

    public j(long j7, er erVar) {
        this.f22357a = j7;
        this.f22358b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ag
    public final long a() {
        return this.f22357a;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ag
    public final er b() {
        return this.f22358b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ag) {
            ag agVar = (ag) obj;
            if (this.f22357a == agVar.a() && ht.i(this.f22358b, agVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f22357a;
        return ((((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003) ^ this.f22358b.hashCode();
    }

    public final String toString() {
        return "{" + this.f22357a + SearchAddress.SEPARATOR + String.valueOf(this.f22358b) + "}";
    }
}
