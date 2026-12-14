package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f22161b;

    public f(int i7, er erVar) {
        this.f22160a = i7;
        this.f22161b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.r
    public final int a() {
        return this.f22160a;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.r
    public final er b() {
        return this.f22161b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f22160a == rVar.a() && ht.i(this.f22161b, rVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22160a ^ 1000003) * 1000003) ^ this.f22161b.hashCode();
    }

    public final String toString() {
        return "{" + this.f22160a + SearchAddress.SEPARATOR + String.valueOf(this.f22161b) + "}";
    }
}
