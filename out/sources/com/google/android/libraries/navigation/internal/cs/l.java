package com.google.android.libraries.navigation.internal.cs;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class l extends ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f22084b;

    public l(String str, Integer num) {
        Objects.requireNonNull(str);
        this.f22083a = str;
        Objects.requireNonNull(num);
        this.f22084b = num;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ad
    public final Integer a() {
        return this.f22084b;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.ad
    public final String b() {
        return this.f22083a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad) {
            ad adVar = (ad) obj;
            if (this.f22083a.equals(adVar.b()) && this.f22084b.equals(adVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22083a.hashCode() ^ 1000003) * 1000003) ^ this.f22084b.hashCode();
    }

    public final String toString() {
        return "{" + this.f22083a + SearchAddress.SEPARATOR + this.f22084b + "}";
    }
}
