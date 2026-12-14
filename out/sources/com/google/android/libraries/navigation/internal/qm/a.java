package com.google.android.libraries.navigation.internal.qm;

import com.google.android.libraries.navigation.internal.yc.ge;
import com.google.android.libraries.navigation.internal.yc.jy;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ge f33769a;

    public a(ge geVar) {
        this.f33769a = geVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qm.d
    public final ge a() {
        return this.f33769a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return jy.k(this.f33769a, ((d) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f33769a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BitmapIcon{zoomToIcon=" + jy.g(this.f33769a) + "}";
    }
}
