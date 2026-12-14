package com.google.android.libraries.navigation.internal.rz;

import com.google.android.libraries.navigation.internal.acv.al;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final al f34853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f34854b;

    public b(al alVar, List list) {
        this.f34853a = alVar;
        this.f34854b = list;
    }

    @Override // com.google.android.libraries.navigation.internal.rz.d
    public final al a() {
        return this.f34853a;
    }

    @Override // com.google.android.libraries.navigation.internal.rz.d
    public final List b() {
        return this.f34854b;
    }

    @Override // com.google.android.libraries.navigation.internal.rz.d
    public final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f34853a.equals(dVar.a()) && this.f34854b.equals(dVar.b())) {
                dVar.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f34853a.hashCode() ^ 1000003) * 1000003) ^ this.f34854b.hashCode()) * 1000003) ^ 1237;
    }

    public final String toString() {
        List list = this.f34854b;
        return "FreeNavStorageItem{travelMode=" + String.valueOf(this.f34853a) + ", fakeImplicitDestinations=" + String.valueOf(list) + ", exitOnArrivalAtDestination=false}";
    }
}
