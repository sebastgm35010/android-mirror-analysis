package com.google.android.libraries.navigation.internal.gw;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f25278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gs.k f25279b;

    public a(Class cls, com.google.android.libraries.navigation.internal.gs.k kVar) {
        Objects.requireNonNull(cls);
        this.f25278a = cls;
        Objects.requireNonNull(kVar);
        this.f25279b = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gw.ax
    public final com.google.android.libraries.navigation.internal.gs.k a() {
        return this.f25279b;
    }

    @Override // com.google.android.libraries.navigation.internal.gw.ax
    public final Class b() {
        return this.f25278a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ax) {
            ax axVar = (ax) obj;
            if (this.f25278a.equals(axVar.b()) && this.f25279b.equals(axVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f25278a.hashCode() ^ 1000003) * 1000003) ^ this.f25279b.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.gs.k kVar = this.f25279b;
        return "{" + String.valueOf(this.f25278a) + SearchAddress.SEPARATOR + String.valueOf(kVar) + "}";
    }
}
