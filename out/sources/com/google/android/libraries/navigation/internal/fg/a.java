package com.google.android.libraries.navigation.internal.fg;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f24380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24381c;

    public a(d dVar) {
        Objects.requireNonNull(dVar);
        this.f24380b = dVar;
        this.f24381c = "disabled";
    }

    @Override // com.google.android.libraries.navigation.internal.fg.e
    public final d a() {
        return this.f24380b;
    }

    @Override // com.google.android.libraries.navigation.internal.fg.e
    public final String b() {
        return this.f24381c;
    }

    @Override // com.google.android.libraries.navigation.internal.fg.e
    public final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            eVar.c();
            if (this.f24380b.equals(eVar.a()) && this.f24381c.equals(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f24380b.hashCode() ^ (-721379959)) * 1000003) ^ this.f24381c.hashCode();
    }

    public final String toString() {
        return "{" + ((String) null) + SearchAddress.SEPARATOR + String.valueOf(this.f24380b) + SearchAddress.SEPARATOR + this.f24381c + "}";
    }
}
