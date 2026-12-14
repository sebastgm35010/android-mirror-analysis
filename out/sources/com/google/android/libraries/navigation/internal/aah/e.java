package com.google.android.libraries.navigation.internal.aah;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f7103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final c f7104b;

    public e(c cVar, c cVar2) {
        this.f7103a = cVar;
        this.f7104b = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (eVar.f7104b.equals(this.f7104b) && eVar.f7103a.equals(this.f7103a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f7104b.hashCode() + 31) * 31) + this.f7103a.hashCode();
    }

    public final String toString() {
        return "[" + String.valueOf(this.f7103a) + SearchAddress.SEPARATOR + String.valueOf(this.f7104b) + "]";
    }
}
